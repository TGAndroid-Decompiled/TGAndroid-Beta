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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ag implements vd, im3, q1c, ResultCallback {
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
    public final boolean G() {
        return false;
    }

    @Override
    public final void o(de deVar, int i) {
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
                        TLRPC.User X1 = lj7.s1(i2).X1(Long.valueOf(j));
                        String obj3 = editText.getText().toString();
                        String obj4 = editText2.getText().toString();
                        String str = X1.first_name;
                        String str2 = X1.last_name;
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
                        TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                        updateprofile.flags = 3;
                        updateprofile.first_name = obj3;
                        X1.first_name = obj3;
                        updateprofile.last_name = obj4;
                        X1.last_name = obj4;
                        TLRPC.User X12 = lj7.s1(i2).X1(Long.valueOf(dlc.h(i2).e()));
                        if (X12 != null) {
                            X12.first_name = updateprofile.first_name;
                            X12.last_name = updateprofile.last_name;
                        }
                        dlc.h(i2).u(true);
                        rv7.f(i2).k(49, new Object[0]);
                        rv7.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new eh2((byte) 0));
                        rv7.e().k(298, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = M0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            deVar.dismiss();
                            return;
                        }
                        M0.title = obj5;
                        rv7.f(i2).k(2, 16);
                        lj7.s1(i2).A(j2, obj5, null);
                        rv7.e().k(298, 3, Long.valueOf(j));
                    }
                    deVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = lj7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new nx0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                rv7.f(i2).k(305, new Object[0]);
                py6.d0(i2).l2(py6.f2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        h1c h1cVar = (h1c) this.d;
        ug2 ug2Var = (ug2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = ug2Var.b;
            if (drawable instanceof xn7) {
                xn7 xn7Var = (xn7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                xn7Var.v(i, h1c.f((Bitmap) pair.second));
                xn7Var.w(h1cVar.M);
            }
            h1cVar.invalidate();
        }
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, z9c z9cVar) {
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
        final long j = ((yl7) arrayList.get(0)).a;
        Activity parentActivity = om3Var2.getParentActivity();
        final int i4 = this.b;
        final zu0 zu0Var = new zu0(z9cVar, om3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        lj7 s1 = lj7.s1(i4);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User X1 = lj7.s1(i4).X1(Long.valueOf(j));
            str2 = rlc.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                ev0.a(parentActivity, i4, j2, j, botVerifierSettings, zu0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            user2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = lj7.s1(i4).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            str2 = str;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                ev0.a(activity, i4, j2, j, botVerifierSettings, zu0Var);
                return true;
            }
            i4 = i4;
            chat = M0;
            user = null;
            user2 = M0;
        }
        boolean z4 = z3;
        final vy0 i6 = ct8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout k = zu2.k(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        k.setPadding(bm.M(16.0f), bm.M(20.0f), bm.M(16.0f), bm.M(8.0f));
        k.setClipChildren(false);
        k.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = bm.M(28.0f);
        int M2 = bm.M(28.0f);
        int i7 = cyb.Li;
        ShapeDrawable Z = cyb.Z(M, M2, cyb.v0(null, i7, false));
        azb M3 = ezb.M(i7);
        frameLayout.setBackground(Z);
        ezb.j(frameLayout, Z, M3, null, null);
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.k(user2);
        mf0Var.g(user2, ad0Var);
        frameLayout.addView(mf0Var, h3f.e(28, 28, 51));
        mf0 mf0Var2 = new mf0(activity);
        mf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(cyb.v0(null, cyb.t9, false), PorterDuff.Mode.SRC_IN));
        int i8 = 3;
        mf0Var2.setAnimatedEmojiDrawable(qm.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(mf0Var2, h3f.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        vva vvaVar = new vva(activity);
        ezb.W(vvaVar, cyb.d5, null);
        vvaVar.setTextSize(13);
        vvaVar.setEllipsizeByGradient(true);
        vvaVar.l(str2, false);
        vvaVar.setWidthWrapContent(true);
        frameLayout.addView(vvaVar, h3f.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        k.addView(frameLayout, h3f.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i9 = cyb.A6;
        ezb.X(textView, i9, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (rlc.v(user3)) {
            textView.setText(hi6.M0(2131752903, null));
        } else if (user3 != null) {
            textView.setText(hi6.M0(2131752896, null));
        } else if (bf2.V(chat2)) {
            textView.setText(hi6.M0(2131752902, null));
        } else {
            textView.setText(hi6.M0(2131752898, null));
        }
        textView.setTypeface(bm.o());
        k.addView(textView, h3f.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        ezb.X(textView2, i9, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        rv7.i(textView2);
        textView2.setText(qy3.m(bm.V2(hi6.a0(null, null, 2131752897, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        k.addView(textView2, h3f.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = lj7.s1(i4).n4.O2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final x28 x28Var = new x28(activity, null);
        x28Var.setForceForceUseCenter(true);
        x28Var.setText(hi6.M0(2131752901, null));
        x28Var.setLeftPadding(bm.M(2.0f));
        ezb.X(editTextBoldCursor, i9, null);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        ezb.C(editTextBoldCursor, cyb.fg, null);
        ezb.l(editTextBoldCursor, 36, cyb.gg, null);
        if (hi6.a0) {
            i8 = 5;
        }
        editTextBoldCursor.setGravity(i8);
        editTextBoldCursor.setOnFocusChangeListener(new av0(x28Var, editTextBoldCursor, (byte) 0));
        x28Var.e(editTextBoldCursor);
        x28Var.addView(editTextBoldCursor, h3f.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        k.addView(x28Var, h3f.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new aj());
        editTextBoldCursor.addTextChangedListener(new dv0(editTextBoldCursor, f, x28Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            x28Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            ezb.X(textView3, cyb.v6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752900;
            } else {
                i3 = 2131752899;
            }
            textView3.setText(hi6.M0(i3, null));
            textView3.setPadding(bm.M(14.0f), bm.M(7.0f), bm.M(14.0f), bm.M(27.0f));
            k.addView(textView3, h3f.c(-2.0f, -1));
        } else {
            k.addView(new View(activity), h3f.c(12.0f, -1));
        }
        final o61 o61Var = new o61(null, activity, true);
        o61Var.i(textView.getText(), false, true);
        k.addView(o61Var, h3f.o(-1, 48));
        i6.N = k;
        o61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                o61 o61Var2 = o61.this;
                if (o61Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    x28 x28Var2 = x28Var;
                    x28Var2.a(1.0f);
                    bm.D3(-6.0f, x28Var2, null);
                    return;
                }
                o61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i10 = i4;
                setcustomverification.bot = lj7.s1(i10).o1(j2);
                setcustomverification.peer = lj7.s1(i10).j1(j);
                if (botVerifierSettings2.can_modify_custom_description) {
                    String obj = editTextBoldCursor2.getText().toString();
                    if (!TextUtils.isEmpty(obj)) {
                        TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                        setcustomverification.custom_description = tL_textWithEntities2;
                        tL_textWithEntities2.text = obj;
                    }
                } else {
                    setcustomverification.custom_description = botVerifierSettings2.custom_description;
                }
                ConnectionsManager.getInstance(i10).sendRequest(setcustomverification, new oo0(o61Var2, i6, zu0Var, (byte) 6));
            }
        });
        i6.O0 = true;
        i6.P0 = true;
        i6.show();
        return true;
    }

    @Override
    public final void run() {
        ct6 ct6Var = (ct6) this.d;
        ct6Var.e1.set(((ed3) ct6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean v(om3 om3Var) {
        return false;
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

    public ag(ct6 ct6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = ct6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public ag(h1c h1cVar, long j, ug2 ug2Var, int i) {
        this.d = h1cVar;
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
