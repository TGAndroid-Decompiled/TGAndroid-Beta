package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tlgen.TLMethod_account_updateProfile;
import org.telegram.tlgen.TLMethod_bots_setCustomVerification;
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ag implements vd, im3, e4c, ResultCallback {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public ag(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        v3c v3cVar = (v3c) this.d;
        ug2 ug2Var = (ug2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = ug2Var.b;
            if (drawable instanceof cp7) {
                cp7 cp7Var = (cp7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                cp7Var.v(i, v3c.f((Bitmap) pair.second));
                cp7Var.w(v3cVar.M);
            }
            v3cVar.invalidate();
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, scc sccVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.User user2;
        int i3;
        om3 om3Var2 = (om3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((dn7) arrayList.get(0)).a;
        Activity parentActivity = om3Var2.getParentActivity();
        final int i4 = this.b;
        final vu0 vu0Var = new vu0(sccVar, om3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        pk7 u1 = pk7.u1(i4);
        final long j2 = this.c;
        u1.Z1(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User Z1 = pk7.u1(i4).Z1(Long.valueOf(j));
            str2 = moc.l(Z1);
            z3 = true;
            if (Z1.bot_verification_icon == botVerifierSettings.icon) {
                av0.a(parentActivity, i4, j2, j, botVerifierSettings, vu0Var);
                return true;
            }
            activity = parentActivity;
            user = Z1;
            chat = null;
            user2 = Z1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = pk7.u1(i4).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            str2 = str;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                av0.a(activity, i4, j2, j, botVerifierSettings, vu0Var);
                return true;
            }
            i4 = i4;
            chat = M0;
            user = null;
            user2 = M0;
        }
        boolean z4 = z3;
        final ry0 j3 = vu8.j(activity, z4, z4 ? 1 : 0, null);
        LinearLayout k = xu2.k(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        k.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(28.0f);
        int M2 = bm.M(28.0f);
        int i6 = p0c.Li;
        ShapeDrawable a0 = p0c.a0(M, M2, p0c.v0(null, i6, false));
        n1c M3 = r1c.M(i6);
        frameLayout.setBackground(a0);
        r1c.j(frameLayout, a0, M3, null, null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.k(user2);
        mf0Var.g(user2, ad0Var);
        frameLayout.addView(mf0Var, o6f.e(28, 28, 51));
        mf0 mf0Var2 = new mf0(activity);
        mf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.t9, false), PorterDuff.Mode.SRC_IN));
        int i7 = 3;
        mf0Var2.setAnimatedEmojiDrawable(qm.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(mf0Var2, o6f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        xxa xxaVar = new xxa(activity);
        r1c.W(xxaVar, p0c.d5, null);
        xxaVar.setTextSize(13);
        xxaVar.setEllipsizeByGradient(true);
        xxaVar.l(str2, false);
        xxaVar.setWidthWrapContent(true);
        frameLayout.addView(xxaVar, o6f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        k.addView(frameLayout, o6f.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i8 = p0c.A6;
        r1c.X(textView, i8, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (moc.v(user3)) {
            textView.setText(wi6.M0(2131752903, null));
        } else if (user3 != null) {
            textView.setText(wi6.M0(2131752896, null));
        } else if (bf2.V(chat2)) {
            textView.setText(wi6.M0(2131752902, null));
        } else {
            textView.setText(wi6.M0(2131752898, null));
        }
        textView.setTypeface(bm.o());
        k.addView(textView, o6f.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        r1c.X(textView2, i8, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        xw7.i(textView2);
        textView2.setText(sy3.m(bm.W2(wi6.a0(null, null, 2131752897, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        k.addView(textView2, o6f.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = pk7.u1(i4).n4.U2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final n48 n48Var = new n48(activity, null);
        n48Var.setForceForceUseCenter(true);
        n48Var.setText(wi6.M0(2131752901, null));
        n48Var.setLeftPadding(bm.M(2.0f));
        r1c.X(editTextBoldCursor, i8, null);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        r1c.C(editTextBoldCursor, p0c.fg, null);
        r1c.l(editTextBoldCursor, 36, p0c.gg, null);
        if (wi6.a0) {
            i7 = 5;
        }
        editTextBoldCursor.setGravity(i7);
        editTextBoldCursor.setOnFocusChangeListener(new wu0(n48Var, editTextBoldCursor, (byte) 0));
        n48Var.e(editTextBoldCursor);
        n48Var.addView(editTextBoldCursor, o6f.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        k.addView(n48Var, o6f.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new aj());
        editTextBoldCursor.addTextChangedListener(new zu0(editTextBoldCursor, f, n48Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            n48Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            r1c.X(textView3, p0c.v6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752900;
            } else {
                i3 = 2131752899;
            }
            textView3.setText(wi6.M0(i3, null));
            textView3.setPadding(bm.M(14.0f), bm.M(7.0f), bm.M(14.0f), bm.M(27.0f));
            k.addView(textView3, o6f.c(-2.0f, -1));
        } else {
            k.addView(new View(activity), o6f.c(12.0f, -1));
        }
        final l61 l61Var = new l61(null, activity, true);
        l61Var.i(textView.getText(), false, true);
        k.addView(l61Var, o6f.o(-1, 48));
        j3.N = k;
        l61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                l61 l61Var2 = l61.this;
                if (l61Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    n48 n48Var2 = n48Var;
                    n48Var2.a(1.0f);
                    bm.E3(-6.0f, n48Var2, null);
                    return;
                }
                l61Var2.setLoading(true);
                TLMethod_bots_setCustomVerification tLMethod_bots_setCustomVerification = new TLMethod_bots_setCustomVerification();
                tLMethod_bots_setCustomVerification.enabled = true;
                int i9 = i4;
                tLMethod_bots_setCustomVerification.bot = pk7.u1(i9).q1(j2);
                tLMethod_bots_setCustomVerification.peer = pk7.u1(i9).l1(j);
                if (botVerifierSettings2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        tLMethod_bots_setCustomVerification.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    tLMethod_bots_setCustomVerification.custom_description = botVerifierSettings2.custom_description;
                }
                ConnectionsManager.getInstance(i9).sendRequest(tLMethod_bots_setCustomVerification, new mo0(l61Var2, j3, vu0Var, (byte) 6));
            }
        });
        j3.O0 = true;
        j3.P0 = true;
        j3.show();
        return true;
    }

    @Override
    public final void run() {
        hu6 hu6Var = (hu6) this.d;
        hu6Var.e1.set(((zc3) hu6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean t(om3 om3Var) {
        return false;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        long j = this.c;
        int i2 = this.b;
        switch (b) {
            case 0:
                EditText editText = (EditText) obj2;
                EditText editText2 = (EditText) obj;
                if (editText.getText() != null) {
                    if (j > 0) {
                        TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(j));
                        String obj3 = editText.getText().toString();
                        String obj4 = editText2.getText().toString();
                        String str = Z1.first_name;
                        String str2 = Z1.last_name;
                        if (str == null) {
                            str = "";
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str.equals(obj3) && str2.equals(obj4)) {
                            deVar.dismiss();
                            return;
                        }
                        TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
                        tLMethod_account_updateProfile.first_name = obj3;
                        Z1.first_name = obj3;
                        tLMethod_account_updateProfile.last_name = obj4;
                        Z1.last_name = obj4;
                        TLRPC.User Z12 = pk7.u1(i2).Z1(Long.valueOf(znc.h(i2).e()));
                        if (Z12 != null) {
                            Z12.first_name = tLMethod_account_updateProfile.first_name;
                            Z12.last_name = tLMethod_account_updateProfile.last_name;
                        }
                        znc.h(i2).u(true);
                        xw7.f(i2).k(49, new Object[0]);
                        xw7.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateProfile, new eh2((byte) 0));
                        xw7.e().k(301, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = M0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            deVar.dismiss();
                            return;
                        }
                        M0.title = obj5;
                        xw7.f(i2).k(2, 16);
                        pk7.u1(i2).A(j2, obj5, null);
                        xw7.e().k(301, 3, Long.valueOf(j));
                    }
                    deVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                tLMethod_messages_toggleBotInAttachMenu.bot = pk7.u1(i2).q1(j);
                tLMethod_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new jx0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                xw7.f(i2).k(308, new Object[0]);
                uz6.e0(i2).m2(uz6.f2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public ag(om3 om3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = om3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public ag(hu6 hu6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = hu6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public ag(v3c v3cVar, long j, ug2 ug2Var, int i) {
        this.d = v3cVar;
        this.c = j;
        this.e = ug2Var;
        this.b = i;
    }

    public ag(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
