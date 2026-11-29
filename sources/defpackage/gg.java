package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.Spannable;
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
public final class gg implements fe, vk3, hp8, lub, ResultCallback {
    public final byte a;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public gg(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
        this.a = (byte) 2;
        this.b = i;
        this.c = j;
        this.d = tL_attachMenuBot;
        this.e = runnable;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void a(do4 do4Var) {
        boolean z;
        sl2 sl2Var = (sl2) this.d;
        long j = this.c;
        pl2 pl2Var = (pl2) this.e;
        int i = this.b;
        synchronized (tl2.d) {
            Spannable spannable = (Spannable) sl2Var.a.get();
            if (spannable != null && sl2Var.b.get(Long.valueOf(j)) == pl2Var) {
                if ((spannable instanceof nl2) && !((nl2) spannable).a) {
                    tl2.a(spannable, i, (g46) do4Var.b);
                    z = true;
                } else {
                    z = false;
                }
                hm.c3(new jl2(sl2Var, j, pl2Var, i, z, do4Var));
            }
        }
    }

    @Override
    public final void onComplete(Object obj) {
        int i;
        cub cubVar = (cub) this.d;
        tf2 tf2Var = (tf2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = tf2Var.b;
            if (drawable instanceof lj7) {
                lj7 lj7Var = (lj7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                lj7Var.r(i, cub.f((Bitmap) pair.second));
                lj7Var.s(cubVar.M);
            }
            cubVar.invalidate();
        }
    }

    @Override
    public final boolean q(bl3 bl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, u2c u2cVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.User user2;
        int i3;
        bl3 bl3Var2 = (bl3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((mh7) arrayList.get(0)).a;
        Activity parentActivity = bl3Var2.getParentActivity();
        final int i4 = this.b;
        final qu0 qu0Var = new qu0(u2cVar, bl3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        ye7 t1 = ye7.t1(i4);
        final long j2 = this.c;
        t1.Y1(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(j));
            str2 = nec.l(Y1);
            z3 = true;
            if (Y1.bot_verification_icon == botVerifierSettings.icon) {
                vu0.a(parentActivity, i4, j2, j, botVerifierSettings, qu0Var);
                return true;
            }
            activity = parentActivity;
            user = Y1;
            chat = null;
            user2 = Y1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat N0 = ye7.t1(i4).N0(Long.valueOf(-j));
            if (N0 == null) {
                str = "";
            } else {
                str = N0.title;
            }
            str2 = str;
            if (N0.bot_verification_icon == botVerifierSettings.icon) {
                vu0.a(activity, i4, j2, j, botVerifierSettings, qu0Var);
                return true;
            }
            i4 = i4;
            chat = N0;
            user = null;
            user2 = N0;
        }
        boolean z4 = z3;
        final my0 i6 = um8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout m = ht2.m(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        m.setPadding(hm.L(16.0f), hm.L(20.0f), hm.L(16.0f), hm.L(8.0f));
        m.setClipChildren(false);
        m.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int L = hm.L(28.0f);
        int L2 = hm.L(28.0f);
        int i7 = brb.Ti;
        ShapeDrawable c0 = brb.c0(L, L2, brb.w0(null, i7, false));
        wrb M = asb.M(i7);
        frameLayout.setBackground(c0);
        asb.j(frameLayout, c0, M, null, null);
        df0 df0Var = new df0(activity);
        df0Var.setRoundRadius(hm.L(28.0f));
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.k(user2);
        df0Var.g(user2, rc0Var);
        frameLayout.addView(df0Var, dve.e(28, 28, 51));
        df0 df0Var2 = new df0(activity);
        df0Var2.setEmojiColorFilter(new PorterDuffColorFilter(brb.w0(null, brb.z9, false), PorterDuff.Mode.SRC_IN));
        int i8 = 3;
        df0Var2.setAnimatedEmojiDrawable(wm.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(df0Var2, dve.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        yoa yoaVar = new yoa(activity);
        asb.W(yoaVar, brb.j5, null);
        yoaVar.setTextSize(13);
        yoaVar.setEllipsizeByGradient(true);
        yoaVar.l(str2, false);
        yoaVar.setWidthWrapContent(true);
        frameLayout.addView(yoaVar, dve.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        m.addView(frameLayout, dve.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i9 = brb.G6;
        asb.X(textView, i9, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (nec.v(user3)) {
            textView.setText(nd6.M0(2131752877, null));
        } else if (user3 != null) {
            textView.setText(nd6.M0(2131752870, null));
        } else if (de2.V(chat2)) {
            textView.setText(nd6.M0(2131752876, null));
        } else {
            textView.setText(nd6.M0(2131752872, null));
        }
        textView.setTypeface(hm.o());
        m.addView(textView, dve.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        asb.X(textView2, i9, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        op7.i(textView2);
        textView2.setText(uw3.m(hm.S2(nd6.a0(null, null, 2131752871, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        m.addView(textView2, dve.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = ye7.t1(i4).m4.N2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final qw7 qw7Var = new qw7(activity, null);
        qw7Var.setForceForceUseCenter(true);
        qw7Var.setText(nd6.M0(2131752875, null));
        qw7Var.setLeftPadding(hm.L(2.0f));
        asb.X(editTextBoldCursor, i9, null);
        editTextBoldCursor.setCursorSize(hm.L(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        asb.C(editTextBoldCursor, brb.lg, null);
        asb.l(editTextBoldCursor, 36, brb.mg, null);
        if (nd6.a0) {
            i8 = 5;
        }
        editTextBoldCursor.setGravity(i8);
        editTextBoldCursor.setOnFocusChangeListener(new ru0(qw7Var, editTextBoldCursor, (byte) 0));
        qw7Var.e(editTextBoldCursor);
        qw7Var.addView(editTextBoldCursor, dve.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        m.addView(qw7Var, dve.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new gj());
        editTextBoldCursor.addTextChangedListener(new uu0(editTextBoldCursor, f, qw7Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            qw7Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            asb.X(textView3, brb.B6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752874;
            } else {
                i3 = 2131752873;
            }
            textView3.setText(nd6.M0(i3, null));
            textView3.setPadding(hm.L(14.0f), hm.L(7.0f), hm.L(14.0f), hm.L(27.0f));
            m.addView(textView3, dve.c(-2.0f, -1));
        } else {
            m.addView(new View(activity), dve.c(12.0f, -1));
        }
        final c61 c61Var = new c61(null, activity, true);
        c61Var.i(textView.getText(), false, true);
        m.addView(c61Var, dve.o(-1, 48));
        i6.O = m;
        c61Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                c61 c61Var2 = c61.this;
                if (c61Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    qw7 qw7Var2 = qw7Var;
                    qw7Var2.a(1.0f);
                    hm.A3(-6.0f, qw7Var2, null);
                    return;
                }
                c61Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i10 = i4;
                setcustomverification.bot = ye7.t1(i10).p1(j2);
                setcustomverification.peer = ye7.t1(i10).k1(j);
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
                ConnectionsManager.getInstance(i10).sendRequest(setcustomverification, new fo0(c61Var2, i6, qu0Var, (byte) 6));
            }
        });
        i6.Q0 = true;
        i6.R0 = true;
        i6.show();
        return true;
    }

    @Override
    public final void run() {
        io6 io6Var = (io6) this.d;
        io6Var.e1.set(((rb3) io6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean s(bl3 bl3Var) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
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
                        TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
                        String obj3 = editText.getText().toString();
                        String obj4 = editText2.getText().toString();
                        String str = Y1.first_name;
                        String str2 = Y1.last_name;
                        if (str == null) {
                            str = "";
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        if (str.equals(obj3) && str2.equals(obj4)) {
                            ieVar.dismiss();
                            return;
                        }
                        TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                        updateprofile.flags = 3;
                        updateprofile.first_name = obj3;
                        Y1.first_name = obj3;
                        updateprofile.last_name = obj4;
                        Y1.last_name = obj4;
                        TLRPC.User Y12 = ye7.t1(i2).Y1(Long.valueOf(aec.h(i2).e()));
                        if (Y12 != null) {
                            Y12.first_name = updateprofile.first_name;
                            Y12.last_name = updateprofile.last_name;
                        }
                        aec.h(i2).u(true);
                        op7.f(i2).k(47, new Object[0]);
                        op7.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new dg2((byte) 0));
                        op7.e().k(296, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = N0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            ieVar.dismiss();
                            return;
                        }
                        N0.title = obj5;
                        op7.f(i2).k(2, 16);
                        ye7.t1(i2).A(j2, obj5, null);
                        op7.e().k(296, 3, Long.valueOf(j));
                    }
                    ieVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = ye7.t1(i2).p1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new ex0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                op7.f(i2).k(303, new Object[0]);
                iu6.d0(i2).l2(iu6.f2 ? 1 : 0, j);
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

    public gg(bl3 bl3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.a = (byte) 1;
        this.d = bl3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public gg(io6 io6Var, ByteBuffer byteBuffer, long j, int i) {
        this.a = (byte) 4;
        this.d = io6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public gg(EditText editText, long j, int i, EditText editText2) {
        this.a = (byte) 0;
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    public gg(Object obj, long j, Object obj2, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.e = obj2;
        this.b = i;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
