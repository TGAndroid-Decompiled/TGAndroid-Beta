package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class n4e extends FrameLayout implements a38 {
    public static final int u0 = 0;
    public final FrameLayout H;
    public final View I;
    public final View J;
    public int K;
    public int L;
    public int M;
    public ValueAnimator N;
    public long O;
    public String P;
    public final ArrayList Q;
    public int R;
    public d4e S;
    public t2e T;
    public boolean U;
    public final esd V;
    public final zc W;
    public final int a;
    public final ArrayList a0;
    public final long b;
    public long b0;
    public final boolean c;
    public Boolean c0;
    public final boolean d;
    public float d0;
    public final krd e;
    public ValueAnimator e0;
    public final tu1 f;
    public boolean f0;
    public float g0;
    public final k79 h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public VelocityTracker l0;
    public boolean m0;
    public final ImageView n;
    public ValueAnimator n0;
    public final TextPaint o0;
    public final HashMap p0;
    public final TextPaint q0;
    public final oo9 r;
    public final TextPaint r0;
    public final i4e s;
    public final TextPaint s0;
    public final TextPaint t0;
    public final EditText w;
    public final Paint x;
    public float y;

    public n4e(Activity activity, int i, long j, krd krdVar, final tu1 tu1Var) {
        super(activity);
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        String str;
        String M0;
        TLRPC.Chat chat;
        TLRPC.User user;
        this.x = new Paint();
        this.K = -1;
        this.M = an.M(288.0f);
        this.P = "";
        this.Q = new ArrayList();
        this.a0 = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.o0 = textPaint;
        textPaint.setTextSize(an.M(13.0f));
        textPaint.setTypeface(an.o());
        this.p0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.q0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.r0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.s0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.t0 = textPaint5;
        textPaint2.setTextSize(an.M(16.0f));
        textPaint2.setTypeface(an.o());
        textPaint3.setTextSize(an.M(13.0f));
        textPaint4.setTextSize(an.M(15.0f));
        de9.o(textPaint5, an.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = krdVar;
        this.f = tu1Var;
        TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
        boolean p0 = yg2.p0(O0);
        this.c = p0;
        if (j == mfe.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        k79 k79Var = new k79(activity, (byte) 19);
        this.h = k79Var;
        k79Var.setElevation(an.M(9.0f));
        k79Var.setOutlineProvider(new sk((byte) 17));
        k79Var.setClipToOutline(true);
        k79Var.setOnTouchListener(new q72((byte) 28));
        addView(k79Var, tzg.e(288, -1, 53));
        int i3 = an.m;
        kq7 w1 = kq7.w1(i);
        vg0 vg0Var = new vg0(activity);
        vg0Var.setRoundRadius(an.M(20.0f));
        je0 je0Var = new je0((krd) null);
        if (z) {
            je0Var.f(1);
            je0Var.p = 0.75f;
            vg0Var.setImageDrawable(je0Var);
            String M02 = qo6.M0(2131745463, null);
            i2 = i3;
            M0 = qo6.G(w1.J1().j.size(), "Chats", new Object[0]);
            z2 = p0;
            z3 = z;
            str = M02;
        } else {
            i2 = i3;
            z2 = p0;
            z3 = z;
            if (p0) {
                if (O0 != null) {
                    chat = w1.O0(Long.valueOf(O0.linked_monoforum_id));
                } else {
                    chat = null;
                }
                chat = chat == null ? O0 : chat;
                if (chat == null) {
                    str = "";
                } else {
                    je0Var.p(chat);
                    vg0Var.g(chat, je0Var);
                    str = chat.title;
                }
                M0 = qo6.M0(2131743432, null);
            } else if (O0 != null) {
                je0Var.p(O0);
                vg0Var.g(O0, je0Var);
                str = O0.title;
                TLRPC.ChatFull P0 = w1.P0(O0.id);
                int i4 = (P0 == null || (i4 = P0.participants_count) <= 0) ? O0.participants_count : i4;
                if (i4 > 0) {
                    M0 = qo6.H(',', "Members", i4);
                } else {
                    M0 = qo6.M0(2131743445, null);
                }
            } else {
                TLRPC.User b2 = w1.b2(Long.valueOf(j));
                if (b2 == null) {
                    str = "";
                } else {
                    je0Var.q(b2);
                    vg0Var.g(b2, je0Var);
                    str = zfe.r(b2);
                }
                M0 = qo6.M0(2131743445, null);
            }
        }
        asb asbVar = new asb(activity);
        int i5 = ord.A6;
        boolean z4 = z2;
        boolean z5 = z3;
        asbVar.setBackground(ord.W(ord.q1(0.06f, ord.u0(i5, krdVar)), 24, 24));
        asbVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                tu1 tu1Var2 = tu1Var;
                switch (b) {
                    case 0:
                        rx1 rx1Var = tu1Var2.a;
                        rx1Var.r0.d();
                        if (rx1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", rx1Var.getUserConfig().e());
                            rx1Var.presentFragment(new xz6(bundle, null));
                            return;
                        }
                        boolean p02 = yg2.p0(rx1Var.e);
                        TLRPC.Chat chat2 = rx1Var.e;
                        if (p02) {
                            rx1Var.presentFragment(ProfileActivity.m3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            rx1Var.presentFragment(ProfileActivity.m3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = rx1Var.f;
                            if (user2 != null) {
                                rx1Var.presentFragment(ProfileActivity.m3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        rx1 rx1Var2 = tu1Var2.a;
                        t7 t7Var = rx1Var2.n0;
                        if (t7Var != null && rx1Var2.r0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.f();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = rx1Var2.n0.getPopupLayout();
                            y66 L = y66.L(rx1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.P.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof l8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof c8) {
                                        c8 c8Var = (c8) childAt;
                                        CharSequence text = c8Var.getTextView().getText();
                                        if (c8Var.getIconResId() == 0) {
                                            drawable = c8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) {
                                            drawable2 = new qj9(2131623944, an.M(24.0f), an.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = rx1Var2.x1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (rx1Var2.getMessagesController().t2(rx1Var2.q6, rx1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new bq1(rx1Var2, (byte) 10), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new xk1(rx1Var2, L, (byte) 10), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, ord.z8, ord.y8, new qo1(rx1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof qj9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof tj9) {
                                                        tj9 tj9Var = (tj9) c8Var2.getImageView();
                                                        tj9Var.setAnimation((qj9) drawable3);
                                                        tj9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, ord.z8, ord.y8, new tq1(c8Var, (byte) 2));
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view.getHeight());
                            L.c0();
                            return;
                        }
                        return;
                }
            }
        });
        k79Var.addView(asbVar, tzg.f(48.0f, -1, 51, an.M(6.0f), i2 - an.M(1.0f), an.M(52.0f), 0));
        asbVar.addView(vg0Var, tzg.f(40.0f, 40, 51, an.M(6.0f), an.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        int u02 = ord.u0(i5, krdVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u02, mode));
        imageView.setBackground(ord.d0(ord.q1(0.06f, ord.u0(i5, krdVar)), 1, -1));
        imageView.setContentDescription(qo6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                tu1 tu1Var2 = tu1Var;
                switch (b) {
                    case 0:
                        rx1 rx1Var = tu1Var2.a;
                        rx1Var.r0.d();
                        if (rx1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", rx1Var.getUserConfig().e());
                            rx1Var.presentFragment(new xz6(bundle, null));
                            return;
                        }
                        boolean p02 = yg2.p0(rx1Var.e);
                        TLRPC.Chat chat2 = rx1Var.e;
                        if (p02) {
                            rx1Var.presentFragment(ProfileActivity.m3(-chat2.linked_monoforum_id));
                            return;
                        } else if (chat2 != null) {
                            rx1Var.presentFragment(ProfileActivity.m3(-chat2.id));
                            return;
                        } else {
                            TLRPC.User user2 = rx1Var.f;
                            if (user2 != null) {
                                rx1Var.presentFragment(ProfileActivity.m3(user2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        rx1 rx1Var2 = tu1Var2.a;
                        t7 t7Var = rx1Var2.n0;
                        if (t7Var != null && rx1Var2.r0 != null) {
                            t7Var.z();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.f();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = rx1Var2.n0.getPopupLayout();
                            y66 L = y66.L(rx1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.P.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof l8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof c8) {
                                        c8 c8Var = (c8) childAt;
                                        CharSequence text = c8Var.getTextView().getText();
                                        if (c8Var.getIconResId() == 0) {
                                            drawable = c8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((c8Var.getTag() instanceof Integer) && ((Integer) c8Var.getTag()).intValue() == 29) {
                                            drawable2 = new qj9(2131623944, an.M(24.0f), an.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = rx1Var2.x1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (rx1Var2.getMessagesController().t2(rx1Var2.q6, rx1Var2.c(), null)) {
                                                L.b(c8Var.getIconResId(), text, new bq1(rx1Var2, (byte) 10), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new xk1(rx1Var2, L, (byte) 10), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, ord.z8, ord.y8, new qo1(rx1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof qj9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof tj9) {
                                                        tj9 tj9Var = (tj9) c8Var2.getImageView();
                                                        tj9Var.setAnimation((qj9) drawable3);
                                                        tj9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, ord.z8, ord.y8, new tq1(c8Var, (byte) 2));
                                        }
                                        z6 = false;
                                    }
                                }
                            }
                            L.Y(5);
                            L.d0(0.0f, -view.getHeight());
                            L.c0();
                            return;
                        }
                        return;
                }
            }
        });
        k79Var.addView(imageView, tzg.f(40.0f, 40, 53, 0, an.M(3.0f) + i2, an.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(an.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(ord.u0(i5, krdVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        asbVar.addView(textView, tzg.f(-2.0f, -1, 51, an.M(58.0f), an.M(7.0f), an.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = ord.s6;
        textView2.setTextColor(ord.u0(i6, krdVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        asbVar.addView(textView2, tzg.f(-2.0f, -1, 51, an.M(58.0f), an.M(26.0f), an.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = an.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new g4e(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232517);
        imageView2.setColorFilter(new PorterDuffColorFilter(ord.u0(i6, krdVar), mode));
        frameLayout.addView(imageView2, tzg.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(qo6.M0(2131745398, null));
        editText.setHintTextColor(ord.u0(i6, krdVar));
        editText.setTextColor(ord.u0(i5, krdVar));
        editText.addTextChangedListener(new is6(this, (byte) 24));
        frameLayout.addView(editText, tzg.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        k79Var.addView(frameLayout, tzg.f(48.0f, -1, 51, an.M(12.0f) - M, (an.M(56.0f) + i2) - M, an.M(8.0f) - M, 0));
        oo9 oo9Var = new oo9(activity, krdVar);
        this.r = oo9Var;
        oo9Var.setLayoutManager(new xh6());
        oo9Var.setPadding(0, an.M(4.0f), 0, an.M(8.0f));
        oo9Var.setClipToPadding(false);
        oo9Var.setVerticalScrollBarEnabled(false);
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        d93 d93Var = d93.h;
        lh3Var.i = d93Var;
        lh3Var.n(350L);
        lh3Var.d = (short) 160;
        oo9Var.setItemAnimator(lh3Var);
        oo9Var.setSelectorRadius(an.M(16.0f));
        oo9Var.setSelectorDrawableColor(ord.q1(0.06f, ord.u0(i5, krdVar)));
        i4e i4eVar = new i4e(this);
        this.s = i4eVar;
        oo9Var.setAdapter(i4eVar);
        oo9Var.setOnItemClickListener(new k0(this, tu1Var, (byte) 22));
        oo9Var.setOnItemLongClickListener((eo9) new m6a(this, tu1Var, (byte) 21));
        oo9Var.l(new h4e(this, i, j));
        k79Var.addView(oo9Var, tzg.f(-1.0f, -1, 119, an.M(8.0f), an.M(100.0f) + i2, an.M(8.0f), 0));
        esd esdVar = new esd(activity, krdVar, (byte) 13);
        this.V = esdVar;
        esdVar.setLayoutManager(new xh6(0, false));
        esdVar.setPadding(an.M(9.0f), 0, an.M(9.0f), 0);
        esdVar.setClipToPadding(false);
        esdVar.setHorizontalScrollBarEnabled(false);
        esdVar.setOverScrollMode(2);
        lh3 lh3Var2 = new lh3();
        lh3Var2.m = false;
        lh3Var2.C = false;
        lh3Var2.o(d93Var);
        lh3Var2.n(320L);
        esdVar.setItemAnimator(lh3Var2);
        zc zcVar = new zc(this, (byte) 14);
        this.W = zcVar;
        esdVar.setAdapter(zcVar);
        esdVar.setOnItemClickListener(new ig9(this, (byte) 28));
        esdVar.setVisibility(8);
        k79Var.addView(esdVar, tzg.f(36.0f, -1, 51, 0, an.M(100.0f) + i2, 0, 0));
        int i7 = ord.X5;
        int u03 = ord.u0(i7, krdVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u03, gr2.p(u03, 0)}));
        k79Var.addView(view, tzg.f(an.M(16.0f), -1, 51, 0, an.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.J = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u03, gr2.p(u03, 0)}));
        k79Var.addView(view2, tzg.e(-1, 24, 87));
        this.I = view;
        o();
        if (j > 0) {
            user = kq7.w1(i).b2(Long.valueOf(j));
        } else {
            user = null;
        }
        if (!z4 && !z5 && ((O0 != null && yg2.w(15, O0)) || zfe.x(user))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(an.M(25.0f));
            gradientDrawable.setColor(gr2.p(u03, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(an.M(2.0f));
            frameLayout2.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(an.o());
            int i8 = ord.Bi;
            textView3.setTextColor(ord.u0(i8, krdVar));
            textView3.setText(qo6.M0(2131747885, null));
            textView3.setGravity(17);
            textView3.setPadding(an.M(20.0f), 0, an.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(an.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231183).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(ord.u0(i8, krdVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(ord.Z(an.M(22.0f), ord.u0(ord.xi, krdVar)));
            m6h.a(textView3);
            textView3.setOnClickListener(new tld(this, tu1Var, (byte) 5));
            frameLayout2.addView(textView3, tzg.c(44.0f, -2));
            k79Var.addView(frameLayout2, tzg.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.H = frameLayout2;
        }
        k79Var.setBackgroundColor(ord.u0(i7, krdVar));
        setProgress(0.0f);
    }

    private int getPanelWidth() {
        return this.M + this.L;
    }

    private void setTagsShown(boolean z) {
        float f;
        if (this.m0 == z) {
            return;
        }
        this.m0 = z;
        ValueAnimator valueAnimator = this.e0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e0 = null;
        }
        float f2 = this.d0;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.e0 = ofFloat;
        ofFloat.addUpdateListener(new b4e(this, (byte) 1));
        this.e0.addListener(new f4e(this, (byte) 0));
        this.e0.setDuration(320L);
        this.e0.setInterpolator(d93.h);
        this.e0.start();
    }

    public final void a(float f, float f2) {
        long j;
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.N = null;
        }
        float f3 = this.y;
        if (f3 == f) {
            setProgress(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
        this.N = ofFloat;
        ofFloat.addUpdateListener(new b4e(this, (byte) 2));
        this.N.addListener(new f4e(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > an.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.N.setDuration(j);
        this.N.setInterpolator(d93.h);
        this.N.start();
    }

    public final void b(float f) {
        esd esdVar = this.V;
        int childCount = esdVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = esdVar.getChildAt(i);
            float V1 = an.V1(0.6f, 1.0f, f);
            childAt.setScaleX(V1);
            childAt.setScaleY(V1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        d4e d4eVar = this.S;
        if (d4eVar != null) {
            an.r(d4eVar);
            this.S = null;
        }
        if (this.R != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.R, true);
            this.R = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        an.x1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.z5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == e38.m3) {
            if (this.d) {
                n();
            }
        } else if (i == e38.r4) {
            an.e0(this.r, new wo0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int q1 = ord.q1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(q1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        tu1 tu1Var = this.f;
        if (tu1Var != null && this.y > 0.0f) {
            tu1Var.a.I6(canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f0 = true;
        }
        boolean dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (actionMasked != 1 && actionMasked != 3) {
            return dispatchTouchEvent;
        }
        int i = 0;
        this.f0 = false;
        if (this.y <= 0.0f) {
            i = 8;
        }
        setVisibility(i);
        return dispatchTouchEvent;
    }

    public final TLObject e(j4e j4eVar) {
        long n;
        kq7 w1 = kq7.w1(this.a);
        hba hbaVar = j4eVar.b;
        if (hbaVar != null) {
            n = hbaVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = j4eVar.a;
            if (tL_forumTopic != null && this.c) {
                n = dm3.n(tL_forumTopic.from_id);
            } else {
                return null;
            }
        }
        if (n >= 0) {
            return w1.b2(Long.valueOf(n));
        }
        return w1.O0(Long.valueOf(-n));
    }

    public final String f(long j) {
        int i = this.a;
        kq7 w1 = kq7.w1(i);
        if (j == mfe.h(i).e()) {
            return qo6.M0(2131747937, null);
        }
        if (j == 2666000) {
            return qo6.M0(2131754205, null);
        }
        if (j >= 0) {
            return zfe.r(w1.b2(Long.valueOf(j)));
        }
        TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
        if (O0 != null) {
            return O0.title;
        }
        return "";
    }

    public final boolean g() {
        if (!this.d && !this.c && this.b < 0) {
            return true;
        }
        return false;
    }

    public int getContentWidth() {
        return this.M;
    }

    public float getProgress() {
        return this.y;
    }

    public final boolean h() {
        if (this.b0 == 0 && this.c0 == null) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        if (!this.d && !this.c) {
            if (!TextUtils.isEmpty(this.P) || h()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void j() {
        if (this.S == null && this.R == 0 && !this.U && i()) {
            String str = this.P;
            long j = this.b0;
            Boolean bool = this.c0;
            u2e u2eVar = kq7.w1(this.a).m4;
            long j2 = -this.b;
            t2e t2eVar = this.T;
            c4e c4eVar = new c4e(this, str, j, bool);
            u2eVar.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.peer = u2eVar.getMessagesController().n1(-j2);
            Long l = null;
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            tLMethod.q = str;
            if (j != 0) {
                l = Long.valueOf(j);
            }
            tLMethod.icon_emoji_id = l;
            tLMethod.closed = bool;
            if (t2eVar != null) {
                tLMethod.offset_date = t2eVar.a;
                tLMethod.offset_id = t2eVar.b;
                tLMethod.offset_topic = t2eVar.c;
            }
            tLMethod.limit = 50;
            this.R = u2eVar.getConnectionsManager().sendRequest(tLMethod, new zl7(u2eVar, j2, c4eVar, (byte) 19));
        }
    }

    public final boolean k(j4e j4eVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = j4eVar.a;
            if (tL_forumTopic != null) {
                long j = this.b0;
                if (j == 0 || tL_forumTopic.icon_emoji_id == j) {
                    Boolean bool = this.c0;
                    if (bool != null && tL_forumTopic.closed != bool.booleanValue()) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void l(boolean z) {
        long j;
        c();
        this.Q.clear();
        this.T = null;
        this.U = false;
        if (!i()) {
            return;
        }
        d4e d4eVar = new d4e(this, (byte) 0);
        this.S = d4eVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        an.i3(d4eVar, j);
    }

    public final boolean m(j4e j4eVar) {
        String str;
        hba hbaVar = j4eVar.b;
        String str2 = "";
        if (hbaVar != null) {
            String f = f(hbaVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(j4eVar);
            if (e instanceof TLRPC.User) {
                str2 = zfe.r((TLRPC.User) e);
            } else if (e instanceof TLRPC.Chat) {
                str2 = ((TLRPC.Chat) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = j4eVar.a;
                if (tL_forumTopic != null && (str = tL_forumTopic.title) != null) {
                    str2 = str;
                }
            }
        }
        return str2.toLowerCase().contains(this.P);
    }

    public final void n() {
        boolean z;
        float f;
        boolean z2;
        ArrayList m;
        boolean z3;
        String str;
        String str2;
        String str3;
        float f2;
        ArrayList arrayList;
        boolean z4;
        int visibility = getVisibility();
        i4e i4eVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && i4eVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = i4eVar.c;
        String str4 = i4eVar.d;
        n4e n4eVar = i4eVar.e;
        long j = n4eVar.b;
        int i = n4eVar.a;
        String str5 = n4eVar.P;
        boolean z5 = n4eVar.d;
        if (TextUtils.equals(str4, str5) && n4eVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        i4eVar.d = n4eVar.P;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            m = null;
        } else {
            f = 0.0f;
            z2 = z;
            m = kq7.w1(i).m4.m(-j);
        }
        if (!z5) {
            zc zcVar = n4eVar.W;
            ArrayList arrayList4 = n4eVar.a0;
            if (n4eVar.g()) {
                f2 = f;
                arrayList = (ArrayList) kq7.w1(i).m4.f.f(-j);
            } else {
                f2 = f;
                arrayList = null;
            }
            ArrayList arrayList5 = new ArrayList();
            z3 = z5;
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    long longValue = ((Long) obj).longValue();
                    if (longValue != 0) {
                        ArrayList arrayList6 = arrayList;
                        ?? obj2 = new Object();
                        obj2.a = longValue;
                        arrayList5.add(obj2);
                        arrayList = arrayList6;
                    }
                }
            }
            if (n4eVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && n4eVar.h()) {
                n4eVar.b0 = 0L;
                str = null;
                n4eVar.c0 = null;
                n4eVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && n4eVar.d0 > f2) {
                ma maVar = new ma(arrayList7, arrayList5);
                z4 = true;
                re8.a(maVar, true).c(zcVar);
            } else {
                z4 = true;
                zcVar.f();
            }
            n4eVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(n4eVar.P) && !n4eVar.h()) {
            arrayList2.add(new j4e(n4eVar));
        }
        if (z3) {
            ArrayList arrayList8 = kq7.w1(i).J1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                j4e j4eVar = new j4e(n4eVar);
                j4eVar.b = (hba) obj4;
                if (!TextUtils.isEmpty(n4eVar.P) && !n4eVar.m(j4eVar)) {
                    TLObject e = n4eVar.e(j4eVar);
                    if (e instanceof TLRPC.User) {
                        str3 = zfe.p((TLRPC.User) e);
                    } else if (e instanceof TLRPC.Chat) {
                        str3 = yg2.K((TLRPC.Chat) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(n4eVar.P)) {
                    }
                }
                arrayList2.add(j4eVar);
            }
            i4eVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (m != null) {
                int size3 = m.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = m.get(i5);
                    i5++;
                    j4e j4eVar2 = new j4e(n4eVar);
                    j4eVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(n4eVar.P) && !n4eVar.m(j4eVar2)) {
                        TLObject e2 = n4eVar.e(j4eVar2);
                        if (e2 instanceof TLRPC.User) {
                            str2 = zfe.p((TLRPC.User) e2);
                        } else if (e2 instanceof TLRPC.Chat) {
                            str2 = yg2.K((TLRPC.Chat) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(n4eVar.P)) {
                        }
                    }
                    if (n4eVar.k(j4eVar2)) {
                        arrayList2.add(j4eVar2);
                        hashSet.add(Long.valueOf(j4eVar2.a()));
                    }
                }
            }
            if (n4eVar.i()) {
                ArrayList arrayList9 = n4eVar.Q;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    j4e j4eVar3 = new j4e(n4eVar);
                    j4eVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (n4eVar.k(j4eVar3) && hashSet.add(Long.valueOf(j4eVar3.a()))) {
                        arrayList2.add(j4eVar3);
                    }
                }
            }
            i4eVar.E(arrayList3, z7);
        }
        this.r.post(new d4e(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.I;
        if (view2 != null && (view = this.J) != null) {
            oo9 oo9Var = this.r;
            view2.setAlpha(Utilities.i(oo9Var.computeVerticalScrollOffset() / an.M(16.0f), 1.0f, 0.0f));
            if (this.H != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((oo9Var.computeVerticalScrollRange() - oo9Var.computeVerticalScrollOffset()) - oo9Var.computeVerticalScrollExtent()) / an.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        e38.f(i).a(this, e38.z5);
        e38.f(i).a(this, 2);
        e38.f(i).a(this, e38.m3);
        e38.e().a(this, e38.r4);
        if (g()) {
            u2e u2eVar = kq7.w1(i).m4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = u2eVar.n;
            long j2 = -j;
            if (!u2eVar.getMessagesController().F2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - u2eVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                ?? tLMethod = new TLMethod();
                tLMethod.peer = u2eVar.getMessagesController().n1(j2);
                tLMethod.limit = 1;
                u2eVar.getConnectionsManager().sendRequest(tLMethod, new pz2(u2eVar, j, (byte) 7));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        e38.f(i).n(this, e38.z5);
        e38.f(i).n(this, 2);
        e38.f(i).n(this, e38.m3);
        e38.e().n(this, e38.r4);
        c();
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.g0 = motionEvent.getX();
            this.h0 = motionEvent.getY();
            this.i0 = false;
            this.j0 = true;
            this.k0 = this.y;
            VelocityTracker velocityTracker = this.l0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker obtain = VelocityTracker.obtain();
            this.l0 = obtain;
            obtain.addMovement(motionEvent);
            return false;
        }
        if (motionEvent.getActionMasked() == 2 && this.j0) {
            VelocityTracker velocityTracker2 = this.l0;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            float x = motionEvent.getX() - this.g0;
            float y = motionEvent.getY() - this.h0;
            if (x > ViewConfiguration.get(getContext()).getScaledTouchSlop() && Math.abs(x) > Math.abs(y) * 1.5f) {
                this.i0 = true;
                this.g0 = motionEvent.getX();
                return true;
            }
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        WeakHashMap weakHashMap = sne.a;
        w9f a = lne.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.K) {
            this.K = i5;
            oo9 oo9Var = this.r;
            View view = this.J;
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = an.M(8.0f) + i5;
                view.getLayoutParams().height = an.M(64.0f) + i5;
                oo9Var.setPadding(0, an.M(4.0f), 0, an.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = an.M(24.0f) + i5;
                oo9Var.setPadding(0, an.M(4.0f), 0, an.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        rx1 rx1Var;
        t7 y7;
        a aVar;
        WeakHashMap weakHashMap = sne.a;
        w9f a = lne.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = an.J0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.L;
        k79 k79Var = this.h;
        if (i3 != i5) {
            this.L = i3;
            k79Var.getLayoutParams().width = getPanelWidth();
            k79Var.setPadding(0, 0, i3, 0);
            k79Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        tu1 tu1Var = this.f;
        if (tu1Var != null && (y7 = (rx1Var = tu1Var.a).y7()) != null) {
            aVar = ((e) rx1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((y7.getWidth() / 2.0f) + (y7.getX() + ((View) y7.getParent()).getX()))) + an.M(31.0f));
        }
        int max = Math.max(an.M(200.0f), Math.min(an.M(288.0f), (size - this.L) - i4));
        if (max != this.M) {
            this.M = max;
            k79Var.getLayoutParams().width = getPanelWidth();
            k79Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n4e.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCurrentTopic(long j) {
        this.O = j;
        this.s.f();
    }

    public void setMenuAvailable(boolean z) {
        int i;
        ImageView imageView = this.n;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public void setProgress(float f) {
        boolean z;
        int i = 0;
        if (this.y <= 0.0f && f > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.y = Utilities.l(f);
        if (z && this.V != null) {
            ValueAnimator valueAnimator = this.n0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (this.m0 && this.e0 == null) {
                b(0.0f);
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.n0 = ofFloat;
                ofFloat.addUpdateListener(new b4e(this, (byte) 0));
                this.n0.addListener(new f4e(this, (byte) 1));
                this.n0.setDuration(320L);
                this.n0.setInterpolator(d93.h);
                this.n0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.f0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        tu1 tu1Var = this.f;
        if (tu1Var != null) {
            tu1Var.a.q1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= an.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            an.x1(this.w);
        }
    }
}
