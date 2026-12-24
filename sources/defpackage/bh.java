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
public final class bh implements we, aq3, bcc, ResultCallback {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public bh(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        sbc sbcVar = (sbc) this.d;
        bj2 bj2Var = (bj2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = bj2Var.b;
            if (drawable instanceof dv7) {
                dv7 dv7Var = (dv7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                dv7Var.v(i, sbc.f((Bitmap) pair.second));
                dv7Var.w(sbcVar.P);
            }
            sbcVar.invalidate();
        }
    }

    @Override
    public final void run() {
        l07 l07Var = (l07) this.d;
        l07Var.h1.set(((wf3) l07Var.f1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean t(gq3 gq3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, qkc qkcVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.User user2;
        int i3;
        gq3 gq3Var2 = (gq3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((dt7) arrayList.get(0)).a;
        Activity parentActivity = gq3Var2.getParentActivity();
        final int i4 = this.b;
        final mw0 mw0Var = new mw0(qkcVar, gq3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        pq7 v1 = pq7.v1(i4);
        final long j2 = this.c;
        v1.a2(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User a2 = pq7.v1(i4).a2(Long.valueOf(j));
            str2 = uwc.l(a2);
            z3 = true;
            if (a2.bot_verification_icon == botVerifierSettings.icon) {
                rw0.a(parentActivity, i4, j2, j, botVerifierSettings, mw0Var);
                return true;
            }
            activity = parentActivity;
            user = a2;
            chat = null;
            user2 = a2;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat N0 = pq7.v1(i4).N0(Long.valueOf(-j));
            if (N0 == null) {
                str = "";
            } else {
                str = N0.title;
            }
            str2 = str;
            if (N0.bot_verification_icon == botVerifierSettings.icon) {
                rw0.a(activity, i4, j2, j, botVerifierSettings, mw0Var);
                return true;
            }
            i4 = i4;
            chat = N0;
            user = null;
            user2 = N0;
        }
        boolean z4 = z3;
        final i01 j3 = j19.j(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = rl4.m(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        m.setPadding(cn.M(16.0f), cn.M(20.0f), cn.M(16.0f), cn.M(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = cn.M(28.0f);
        int M2 = cn.M(28.0f);
        int i6 = l8c.Li;
        ShapeDrawable a0 = l8c.a0(M, M2, l8c.v0(null, i6, false));
        j9c M3 = n9c.M(i6);
        frameLayout.setBackground(a0);
        n9c.j(frameLayout, a0, M3, null, null);
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(28.0f));
        le0 le0Var = new le0((h8c) null);
        le0Var.k(user2);
        yg0Var.g(user2, le0Var);
        frameLayout.addView(yg0Var, mgf.e(28, 28, 51));
        yg0 yg0Var2 = new yg0(activity);
        yg0Var2.setEmojiColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.t9, false), PorterDuff.Mode.SRC_IN));
        int i7 = 3;
        yg0Var2.setAnimatedEmojiDrawable(rn.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(yg0Var2, mgf.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        p5b p5bVar = new p5b(activity);
        n9c.W(p5bVar, l8c.d5, null);
        p5bVar.setTextSize(13);
        p5bVar.setEllipsizeByGradient(true);
        p5bVar.l(str2, false);
        p5bVar.setWidthWrapContent(true);
        frameLayout.addView(p5bVar, mgf.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, mgf.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i8 = l8c.A6;
        n9c.X(textView, i8, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (uwc.v(user3)) {
            textView.setText(xo6.M0(2131752871, null));
        } else if (user3 != null) {
            textView.setText(xo6.M0(2131752864, null));
        } else if (hh2.V(chat2)) {
            textView.setText(xo6.M0(2131752870, null));
        } else {
            textView.setText(xo6.M0(2131752866, null));
        }
        textView.setTypeface(cn.o());
        m.addView(textView, mgf.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        n9c.X(textView2, i8, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        j38.i(textView2);
        textView2.setText(u24.m(cn.W2(xo6.a0(null, null, 2131752865, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, mgf.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = pq7.v1(i4).r4.U2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final ab8 ab8Var = new ab8(activity, null);
        ab8Var.setForceForceUseCenter(true);
        ab8Var.setText(xo6.M0(2131752869, null));
        ab8Var.setLeftPadding(cn.M(2.0f));
        n9c.X(editTextBoldCursor, i8, null);
        editTextBoldCursor.setCursorSize(cn.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        n9c.C(editTextBoldCursor, l8c.fg, null);
        n9c.l(editTextBoldCursor, 36, l8c.gg, null);
        if (xo6.a0) {
            i7 = 5;
        }
        editTextBoldCursor.setGravity(i7);
        editTextBoldCursor.setOnFocusChangeListener(new nw0(ab8Var, editTextBoldCursor, (byte) 0));
        ab8Var.e(editTextBoldCursor);
        ab8Var.addView(editTextBoldCursor, mgf.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(ab8Var, mgf.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new bk());
        editTextBoldCursor.addTextChangedListener(new qw0(editTextBoldCursor, f, ab8Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            ab8Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            n9c.X(textView3, l8c.v6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752868;
            } else {
                i3 = 2131752867;
            }
            textView3.setText(xo6.M0(i3, null));
            textView3.setPadding(cn.M(14.0f), cn.M(7.0f), cn.M(14.0f), cn.M(27.0f));
            m.addView(textView3, mgf.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), mgf.c(12.0f, -1));
        }
        final f81 f81Var = new f81(null, activity, true);
        f81Var.i(textView.getText(), false, true);
        m.addView(f81Var, mgf.o(-1, 48));
        j3.Q = m;
        f81Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                f81 f81Var2 = f81.this;
                if (f81Var2.U) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    ab8 ab8Var2 = ab8Var;
                    ab8Var2.a(1.0f);
                    cn.E3(-6.0f, ab8Var2, null);
                    return;
                }
                f81Var2.setLoading(true);
                TLMethod_bots_setCustomVerification tLMethod_bots_setCustomVerification = new TLMethod_bots_setCustomVerification();
                tLMethod_bots_setCustomVerification.enabled = true;
                int i9 = i4;
                tLMethod_bots_setCustomVerification.bot = pq7.v1(i9).r1(j2);
                tLMethod_bots_setCustomVerification.peer = pq7.v1(i9).m1(j);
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
                ConnectionsManager.getInstance(i9).sendRequest(tLMethod_bots_setCustomVerification, new eq0(f81Var2, j3, mw0Var, (byte) 6));
            }
        });
        j3.R0 = true;
        j3.S0 = true;
        j3.show();
        return true;
    }

    @Override
    public final boolean v(gq3 gq3Var) {
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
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
                        TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(j));
                        String obj3 = editText.getText().toString();
                        String obj4 = editText2.getText().toString();
                        String str = a2.first_name;
                        String str2 = a2.last_name;
                        if (str == null) {
                            str = "";
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str.equals(obj3) && str2.equals(obj4)) {
                            efVar.dismiss();
                            return;
                        }
                        TLMethod_account_updateProfile tLMethod_account_updateProfile = new TLMethod_account_updateProfile();
                        tLMethod_account_updateProfile.first_name = obj3;
                        a2.first_name = obj3;
                        tLMethod_account_updateProfile.last_name = obj4;
                        a2.last_name = obj4;
                        TLRPC.User a22 = pq7.v1(i2).a2(Long.valueOf(hwc.h(i2).e()));
                        if (a22 != null) {
                            a22.first_name = tLMethod_account_updateProfile.first_name;
                            a22.last_name = tLMethod_account_updateProfile.last_name;
                        }
                        hwc.h(i2).u(true);
                        j38.f(i2).k(49, new Object[0]);
                        j38.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_updateProfile, new lj2((byte) 0));
                        j38.e().k(302, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = N0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            efVar.dismiss();
                            return;
                        }
                        N0.title = obj5;
                        j38.f(i2).k(2, 16);
                        pq7.v1(i2).A(j2, obj5, null);
                        j38.e().k(302, 3, Long.valueOf(j));
                    }
                    efVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
                tLMethod_messages_toggleBotInAttachMenu.bot = pq7.v1(i2).r1(j);
                tLMethod_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new az0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                j38.f(i2).k(309, new Object[0]);
                x57.e0(i2).m2(x57.i2 ? 1 : 0, j);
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

    public bh(gq3 gq3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = gq3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public bh(l07 l07Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = l07Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public bh(sbc sbcVar, long j, bj2 bj2Var, int i) {
        this.d = sbcVar;
        this.c = j;
        this.e = bj2Var;
        this.b = i;
    }

    public bh(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
