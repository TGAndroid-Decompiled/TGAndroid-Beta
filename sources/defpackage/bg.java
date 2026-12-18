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
public final class bg implements wd, vo3, z9c, ResultCallback {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public bg(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        q9c q9cVar = (q9c) this.d;
        xh2 xh2Var = (xh2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = xh2Var.b;
            if (drawable instanceof rt7) {
                rt7 rt7Var = (rt7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                rt7Var.v(i, q9c.f((Bitmap) pair.second));
                rt7Var.w(q9cVar.P);
            }
            q9cVar.invalidate();
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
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
                        TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(j));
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
                            eeVar.dismiss();
                            return;
                        }
                        TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                        updateprofile.flags = 3;
                        updateprofile.first_name = obj3;
                        X1.first_name = obj3;
                        updateprofile.last_name = obj4;
                        X1.last_name = obj4;
                        TLRPC.User X12 = ep7.s1(i2).X1(Long.valueOf(ztc.h(i2).e()));
                        if (X12 != null) {
                            X12.first_name = updateprofile.first_name;
                            X12.last_name = updateprofile.last_name;
                        }
                        ztc.h(i2).u(true);
                        v18.f(i2).k(49, new Object[0]);
                        v18.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new hi2((byte) 0));
                        v18.e().k(298, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = M0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            eeVar.dismiss();
                            return;
                        }
                        M0.title = obj5;
                        v18.f(i2).k(2, 16);
                        ep7.s1(i2).A(j2, obj5, null);
                        v18.e().k(298, 3, Long.valueOf(j));
                    }
                    eeVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = ep7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new by0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                v18.f(i2).k(305, new Object[0]);
                l47.d0(i2).l2(l47.i2 ? 1 : 0, j);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final void run() {
        az6 az6Var = (az6) this.d;
        az6Var.h1.set(((te3) az6Var.f1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean t(bp3 bp3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, lic licVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.User user2;
        int i3;
        bp3 bp3Var2 = (bp3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((rr7) arrayList.get(0)).a;
        Activity parentActivity = bp3Var2.getParentActivity();
        final int i4 = this.b;
        final nv0 nv0Var = new nv0(licVar, bp3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        ep7 s1 = ep7.s1(i4);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User X1 = ep7.s1(i4).X1(Long.valueOf(j));
            str2 = muc.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                sv0.a(parentActivity, i4, j2, j, botVerifierSettings, nv0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            user2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = ep7.s1(i4).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            str2 = str;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                sv0.a(activity, i4, j2, j, botVerifierSettings, nv0Var);
                return true;
            }
            i4 = i4;
            chat = M0;
            user = null;
            user2 = M0;
        }
        boolean z4 = z3;
        final jz0 i6 = wz8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = nk4.m(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        m.setPadding(cm.M(16.0f), cm.M(20.0f), cm.M(16.0f), cm.M(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = cm.M(28.0f);
        int M2 = cm.M(28.0f);
        int i7 = j6c.Li;
        ShapeDrawable Z = j6c.Z(M, M2, j6c.v0(null, i7, false));
        i7c M3 = m7c.M(i7);
        frameLayout.setBackground(Z);
        m7c.j(frameLayout, Z, M3, null, null);
        xf0 xf0Var = new xf0(activity);
        xf0Var.setRoundRadius(cm.M(28.0f));
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(user2);
        xf0Var.g(user2, ld0Var);
        frameLayout.addView(xf0Var, zdf.e(28, 28, 51));
        xf0 xf0Var2 = new xf0(activity);
        xf0Var2.setEmojiColorFilter(new PorterDuffColorFilter(j6c.v0(null, j6c.t9, false), PorterDuff.Mode.SRC_IN));
        int i8 = 3;
        xf0Var2.setAnimatedEmojiDrawable(rm.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(xf0Var2, zdf.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        t3b t3bVar = new t3b(activity);
        m7c.W(t3bVar, j6c.d5, null);
        t3bVar.setTextSize(13);
        t3bVar.setEllipsizeByGradient(true);
        t3bVar.l(str2, false);
        t3bVar.setWidthWrapContent(true);
        frameLayout.addView(t3bVar, zdf.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, zdf.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i9 = j6c.A6;
        m7c.X(textView, i9, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (muc.v(user3)) {
            textView.setText(on6.M0(2131752903, null));
        } else if (user3 != null) {
            textView.setText(on6.M0(2131752896, null));
        } else if (dg2.V(chat2)) {
            textView.setText(on6.M0(2131752902, null));
        } else {
            textView.setText(on6.M0(2131752898, null));
        }
        textView.setTypeface(cm.o());
        m.addView(textView, zdf.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        m7c.X(textView2, i9, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        v18.i(textView2);
        textView2.setText(m14.m(cm.V2(on6.a0(null, null, 2131752897, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, zdf.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = ep7.s1(i4).q4.P2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final l98 l98Var = new l98(activity, null);
        l98Var.setForceForceUseCenter(true);
        l98Var.setText(on6.M0(2131752901, null));
        l98Var.setLeftPadding(cm.M(2.0f));
        m7c.X(editTextBoldCursor, i9, null);
        editTextBoldCursor.setCursorSize(cm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        m7c.C(editTextBoldCursor, j6c.fg, null);
        m7c.l(editTextBoldCursor, 36, j6c.gg, null);
        if (on6.a0) {
            i8 = 5;
        }
        editTextBoldCursor.setGravity(i8);
        editTextBoldCursor.setOnFocusChangeListener(new ov0(l98Var, editTextBoldCursor, (byte) 0));
        l98Var.e(editTextBoldCursor);
        l98Var.addView(editTextBoldCursor, zdf.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(l98Var, zdf.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new bj());
        editTextBoldCursor.addTextChangedListener(new rv0(editTextBoldCursor, f, l98Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            l98Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            m7c.X(textView3, j6c.v6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752900;
            } else {
                i3 = 2131752899;
            }
            textView3.setText(on6.M0(i3, null));
            textView3.setPadding(cm.M(14.0f), cm.M(7.0f), cm.M(14.0f), cm.M(27.0f));
            m.addView(textView3, zdf.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), zdf.c(12.0f, -1));
        }
        final f71 f71Var = new f71(null, activity, true);
        f71Var.i(textView.getText(), false, true);
        m.addView(f71Var, zdf.o(-1, 48));
        i6.Q = m;
        f71Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                f71 f71Var2 = f71.this;
                if (f71Var2.U) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    l98 l98Var2 = l98Var;
                    l98Var2.a(1.0f);
                    cm.D3(-6.0f, l98Var2, null);
                    return;
                }
                f71Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i10 = i4;
                setcustomverification.bot = ep7.s1(i10).o1(j2);
                setcustomverification.peer = ep7.s1(i10).j1(j);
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
                ConnectionsManager.getInstance(i10).sendRequest(setcustomverification, new ep0(f71Var2, i6, nv0Var, (byte) 6));
            }
        });
        i6.R0 = true;
        i6.S0 = true;
        i6.show();
        return true;
    }

    @Override
    public final boolean v(bp3 bp3Var) {
        return false;
    }

    @Override
    public final void onError(TLRPC.TL_error tL_error) {
    }

    public bg(bp3 bp3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = bp3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public bg(az6 az6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = az6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public bg(q9c q9cVar, long j, xh2 xh2Var, int i) {
        this.d = q9cVar;
        this.c = j;
        this.e = xh2Var;
        this.b = i;
    }

    public bg(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
