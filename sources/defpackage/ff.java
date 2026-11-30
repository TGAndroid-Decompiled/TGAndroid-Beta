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
public final class ff implements fd, ak3, gvb, ResultCallback {
    public final byte a = 2;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public ff(int i, long j, TLRPC.TL_attachMenuBot tL_attachMenuBot, Runnable runnable) {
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
    public final void onComplete(Object obj) {
        int i;
        xub xubVar = (xub) this.d;
        xe2 xe2Var = (xe2) this.e;
        Pair pair = (Pair) obj;
        if (pair != null && ((Long) pair.first).longValue() == this.c) {
            Drawable drawable = xe2Var.b;
            if (drawable instanceof sj7) {
                sj7 sj7Var = (sj7) drawable;
                if (this.b >= 0) {
                    i = 100;
                } else {
                    i = -100;
                }
                sj7Var.r(i, xub.f((Bitmap) pair.second));
                sj7Var.s(xubVar.M);
            }
            xubVar.invalidate();
        }
    }

    @Override
    public final boolean q(gk3 gk3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r3c r3cVar) {
        boolean z3;
        Activity activity;
        String str;
        String str2;
        TLRPC.Chat chat;
        TLRPC.User user;
        TLRPC.User user2;
        int i3;
        gk3 gk3Var2 = (gk3) this.d;
        final TL_bots.BotVerifierSettings botVerifierSettings = (TL_bots.BotVerifierSettings) this.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        final long j = ((th7) arrayList.get(0)).a;
        Activity parentActivity = gk3Var2.getParentActivity();
        final int i4 = this.b;
        final qt0 qt0Var = new qt0(r3cVar, gk3Var2, j, i4);
        if (parentActivity == null) {
            return true;
        }
        ef7 s1 = ef7.s1(i4);
        final long j2 = this.c;
        s1.X1(Long.valueOf(j2));
        int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i5 >= 0) {
            TLRPC.User X1 = ef7.s1(i4).X1(Long.valueOf(j));
            str2 = jfc.l(X1);
            z3 = true;
            if (X1.bot_verification_icon == botVerifierSettings.icon) {
                vt0.a(parentActivity, i4, j2, j, botVerifierSettings, qt0Var);
                return true;
            }
            activity = parentActivity;
            user = X1;
            chat = null;
            user2 = X1;
        } else {
            z3 = true;
            activity = parentActivity;
            TLRPC.Chat M0 = ef7.s1(i4).M0(Long.valueOf(-j));
            if (M0 == null) {
                str = "";
            } else {
                str = M0.title;
            }
            str2 = str;
            if (M0.bot_verification_icon == botVerifierSettings.icon) {
                vt0.a(activity, i4, j2, j, botVerifierSettings, qt0Var);
                return true;
            }
            i4 = i4;
            chat = M0;
            user = null;
            user2 = M0;
        }
        boolean z4 = z3;
        final nx0 i6 = tn8.i(activity, z4, z4 ? 1 : 0, null);
        LinearLayout l = se4.l(activity, z4 ? 1 : 0);
        TLRPC.User user3 = user;
        TLRPC.Chat chat2 = chat;
        l.setPadding(hl.M(16.0f), hl.M(20.0f), hl.M(16.0f), hl.M(8.0f));
        l.setClipChildren(false);
        l.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = hl.M(28.0f);
        int M2 = hl.M(28.0f);
        int i7 = xrb.Ti;
        ShapeDrawable c0 = xrb.c0(M, M2, xrb.w0(null, i7, false));
        rsb M3 = vsb.M(i7);
        frameLayout.setBackground(c0);
        vsb.j(frameLayout, c0, M3, null, null);
        de0 de0Var = new de0(activity);
        de0Var.setRoundRadius(hl.M(28.0f));
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.k(user2);
        de0Var.g(user2, rb0Var);
        frameLayout.addView(de0Var, rwe.e(28, 28, 51));
        de0 de0Var2 = new de0(activity);
        de0Var2.setEmojiColorFilter(new PorterDuffColorFilter(xrb.w0(null, xrb.z9, false), PorterDuff.Mode.SRC_IN));
        int i8 = 3;
        de0Var2.setAnimatedEmojiDrawable(wl.m(i4, botVerifierSettings.icon, null, 3));
        frameLayout.addView(de0Var2, rwe.d(20, 20.0f, 19, 34.0f, 0.0f, 0.0f, 0.0f));
        xpa xpaVar = new xpa(activity);
        vsb.W(xpaVar, xrb.j5, null);
        xpaVar.setTextSize(13);
        xpaVar.setEllipsizeByGradient(true);
        xpaVar.l(str2, false);
        xpaVar.setWidthWrapContent(true);
        frameLayout.addView(xpaVar, rwe.d(-2, -2.0f, 19, 57.0f, 0.0f, 10.0f, 0.0f));
        l.addView(frameLayout, rwe.t(-2, -2, 1, 16, 0, 16, 0));
        TextView textView = new TextView(activity);
        int i9 = xrb.G6;
        vsb.X(textView, i9, null);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(17);
        if (jfc.v(user3)) {
            textView.setText(xd6.M0(2131752901, null));
        } else if (user3 != null) {
            textView.setText(xd6.M0(2131752894, null));
        } else if (gd2.V(chat2)) {
            textView.setText(xd6.M0(2131752900, null));
        } else {
            textView.setText(xd6.M0(2131752896, null));
        }
        textView.setTypeface(hl.o());
        l.addView(textView, rwe.k(24.0f, 21.0f, 24.0f, 8.33f, -1, -2));
        TextView textView2 = new TextView(activity);
        vsb.X(textView2, i9, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(17);
        lq7.i(textView2);
        textView2.setText(bw3.m(hl.T2(xd6.a0(null, null, 2131752895, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
        l.addView(textView2, rwe.k(24.0f, 0.0f, 24.0f, 22.0f, -1, -2));
        final int f = ef7.s1(i4).l4.O2.f();
        final EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(activity);
        final nx7 nx7Var = new nx7(activity, null);
        nx7Var.setForceForceUseCenter(true);
        nx7Var.setText(xd6.M0(2131752899, null));
        nx7Var.setLeftPadding(hl.M(2.0f));
        vsb.X(editTextBoldCursor, i9, null);
        editTextBoldCursor.setCursorSize(hl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setTextSize(1, 18.0f);
        editTextBoldCursor.setMaxLines(15);
        editTextBoldCursor.setInputType(180225);
        editTextBoldCursor.setTypeface(Typeface.DEFAULT);
        editTextBoldCursor.setSelectAllOnFocus(true);
        vsb.C(editTextBoldCursor, xrb.lg, null);
        vsb.l(editTextBoldCursor, 36, xrb.mg, null);
        if (xd6.a0) {
            i8 = 5;
        }
        editTextBoldCursor.setGravity(i8);
        editTextBoldCursor.setOnFocusChangeListener(new rt0(nx7Var, editTextBoldCursor, (byte) 0));
        nx7Var.e(editTextBoldCursor);
        nx7Var.addView(editTextBoldCursor, rwe.d(-1, -2.0f, 48, 12.0f, 4.0f, 12.0f, 4.0f));
        l.addView(nx7Var, rwe.o(-1, -2));
        editTextBoldCursor.addTextChangedListener(new gi());
        editTextBoldCursor.addTextChangedListener(new ut0(editTextBoldCursor, f, nx7Var));
        TLRPC.TL_textWithEntities tL_textWithEntities = botVerifierSettings.custom_description;
        if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
            editTextBoldCursor.setText(botVerifierSettings.custom_description.text);
            if (!botVerifierSettings.can_modify_custom_description) {
                editTextBoldCursor.setEnabled(false);
                editTextBoldCursor.setFocusable(false);
                editTextBoldCursor.setFocusableInTouchMode(false);
            }
        } else if (!botVerifierSettings.can_modify_custom_description) {
            nx7Var.setVisibility(8);
        }
        if (botVerifierSettings.can_modify_custom_description) {
            TextView textView3 = new TextView(activity);
            vsb.X(textView3, xrb.B6, null);
            textView3.setTextSize(1, 12.0f);
            if (i5 >= 0) {
                i3 = 2131752898;
            } else {
                i3 = 2131752897;
            }
            textView3.setText(xd6.M0(i3, null));
            textView3.setPadding(hl.M(14.0f), hl.M(7.0f), hl.M(14.0f), hl.M(27.0f));
            l.addView(textView3, rwe.c(-2.0f, -1));
        } else {
            l.addView(new View(activity), rwe.c(12.0f, -1));
        }
        final d51 d51Var = new d51(null, activity, true);
        d51Var.i(textView.getText(), false, true);
        l.addView(d51Var, rwe.o(-1, 48));
        i6.O = l;
        d51Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                d51 d51Var2 = d51.this;
                if (d51Var2.R) {
                    return;
                }
                TL_bots.BotVerifierSettings botVerifierSettings2 = botVerifierSettings;
                boolean z5 = botVerifierSettings2.can_modify_custom_description;
                EditTextBoldCursor editTextBoldCursor2 = editTextBoldCursor;
                if (z5 && editTextBoldCursor2.getText().length() > f) {
                    nx7 nx7Var2 = nx7Var;
                    nx7Var2.a(1.0f);
                    hl.B3(-6.0f, nx7Var2, null);
                    return;
                }
                d51Var2.setLoading(true);
                TL_bots.setCustomVerification setcustomverification = new TL_bots.setCustomVerification();
                setcustomverification.enabled = true;
                setcustomverification.flags |= 1;
                int i10 = i4;
                setcustomverification.bot = ef7.s1(i10).o1(j2);
                setcustomverification.peer = ef7.s1(i10).j1(j);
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
                ConnectionsManager.getInstance(i10).sendRequest(setcustomverification, new fn0(d51Var2, i6, qt0Var, (byte) 6));
            }
        });
        i6.Q0 = true;
        i6.R0 = true;
        i6.show();
        return true;
    }

    @Override
    public final void run() {
        ro6 ro6Var = (ro6) this.d;
        ro6Var.e1.set(((va3) ro6Var.c1).m(this.c, this.b, (ByteBuffer) this.e));
    }

    @Override
    public final boolean s(gk3 gk3Var) {
        return false;
    }

    @Override
    public final void u(id idVar, int i) {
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
                        TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(j));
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
                            idVar.dismiss();
                            return;
                        }
                        TL_account.updateProfile updateprofile = new TL_account.updateProfile();
                        updateprofile.flags = 3;
                        updateprofile.first_name = obj3;
                        X1.first_name = obj3;
                        updateprofile.last_name = obj4;
                        X1.last_name = obj4;
                        TLRPC.User X12 = ef7.s1(i2).X1(Long.valueOf(wec.h(i2).e()));
                        if (X12 != null) {
                            X12.first_name = updateprofile.first_name;
                            X12.last_name = updateprofile.last_name;
                        }
                        wec.h(i2).u(true);
                        lq7.f(i2).k(47, new Object[0]);
                        lq7.f(i2).k(2, 1);
                        ConnectionsManager.getInstance(i2).sendRequest(updateprofile, new hf2((byte) 0));
                        lq7.e().k(296, 3, Long.valueOf(j));
                    } else {
                        long j2 = -j;
                        TLRPC.Chat M0 = ef7.s1(i2).M0(Long.valueOf(j2));
                        String obj5 = editText.getText().toString();
                        String str3 = M0.title;
                        if (str3 != null && str3.equals(obj5)) {
                            idVar.dismiss();
                            return;
                        }
                        M0.title = obj5;
                        lq7.f(i2).k(2, 16);
                        ef7.s1(i2).A(j2, obj5, null);
                        lq7.e().k(296, 3, Long.valueOf(j));
                    }
                    idVar.dismiss();
                    return;
                }
                return;
            default:
                Runnable runnable = (Runnable) obj;
                TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
                tL_messages_toggleBotInAttachMenu.bot = ef7.s1(i2).o1(j);
                tL_messages_toggleBotInAttachMenu.enabled = false;
                ConnectionsManager.getInstance(i2).sendRequest(tL_messages_toggleBotInAttachMenu, new fw0(i2, (byte) 0), 66);
                ((TLRPC.TL_attachMenuBot) obj2).show_in_side_menu = false;
                lq7.f(i2).k(303, new Object[0]);
                qu6.d0(i2).l2(qu6.f2 ? 1 : 0, j);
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

    public ff(gk3 gk3Var, int i, long j, TL_bots.BotVerifierSettings botVerifierSettings) {
        this.d = gk3Var;
        this.b = i;
        this.c = j;
        this.e = botVerifierSettings;
    }

    public ff(ro6 ro6Var, ByteBuffer byteBuffer, long j, int i) {
        this.d = ro6Var;
        this.e = byteBuffer;
        this.c = j;
        this.b = i;
    }

    public ff(xub xubVar, long j, xe2 xe2Var, int i) {
        this.d = xubVar;
        this.c = j;
        this.e = xe2Var;
        this.b = i;
    }

    public ff(EditText editText, long j, int i, EditText editText2) {
        this.d = editText;
        this.c = j;
        this.b = i;
        this.e = editText2;
    }

    @Override
    public final void onError(Throwable th) {
    }
}
