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
public final class nve extends FrameLayout implements uv7 {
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
    public dve S;
    public ste T;
    public boolean U;
    public final qje V;
    public final vc W;
    public final int a;
    public final ArrayList a0;
    public final long b;
    public long b0;
    public final boolean c;
    public Boolean c0;
    public final boolean d;
    public float d0;
    public final wie e;
    public ValueAnimator e0;
    public final ft1 f;
    public boolean f0;
    public float g0;
    public final am8 h;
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
    public final kf9 r;
    public final TextPaint r0;
    public final ive s;
    public final TextPaint s0;
    public final TextPaint t0;
    public final EditText w;
    public final Paint x;
    public float y;

    public nve(Activity activity, int i, long j, wie wieVar, final ft1 ft1Var) {
        super(activity);
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        String str;
        String M0;
        tub tubVar;
        qzc qzcVar;
        this.x = new Paint();
        this.K = -1;
        this.M = nm.M(288.0f);
        this.P = "";
        this.Q = new ArrayList();
        this.a0 = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.o0 = textPaint;
        textPaint.setTextSize(nm.M(13.0f));
        textPaint.setTypeface(nm.o());
        this.p0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.q0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.r0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.s0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.t0 = textPaint5;
        textPaint2.setTextSize(nm.M(16.0f));
        textPaint2.setTypeface(nm.o());
        textPaint3.setTextSize(nm.M(13.0f));
        textPaint4.setTextSize(nm.M(15.0f));
        g59.o(textPaint5, nm.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = wieVar;
        this.f = ft1Var;
        tub O0 = gj7.w1(i).O0(Long.valueOf(-j));
        boolean p0 = pe2.p0(O0);
        this.c = p0;
        if (j == b6f.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        am8 am8Var = new am8(activity, (byte) 24);
        this.h = am8Var;
        am8Var.setElevation(nm.M(9.0f));
        am8Var.setOutlineProvider(new hk((byte) 22));
        am8Var.setClipToOutline(true);
        am8Var.setOnTouchListener(new q52((byte) 28));
        addView(am8Var, nqh.e(288, -1, 53));
        int i3 = nm.m;
        gj7 w1 = gj7.w1(i);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(20.0f));
        sd0 sd0Var = new sd0((wie) null);
        if (z) {
            sd0Var.f(1);
            sd0Var.p = 0.75f;
            cg0Var.setImageDrawable(sd0Var);
            String M02 = ki6.M0(2131745463, null);
            i2 = i3;
            M0 = ki6.G(w1.J1().j.size(), "Chats", new Object[0]);
            z2 = p0;
            z3 = z;
            str = M02;
        } else {
            i2 = i3;
            z2 = p0;
            z3 = z;
            if (p0) {
                if (O0 != null) {
                    tubVar = w1.O0(Long.valueOf(O0.linked_monoforum_id));
                } else {
                    tubVar = null;
                }
                tubVar = tubVar == null ? O0 : tubVar;
                if (tubVar == null) {
                    str = "";
                } else {
                    sd0Var.o(tubVar);
                    cg0Var.g(tubVar, sd0Var);
                    str = tubVar.title;
                }
                M0 = ki6.M0(2131743432, null);
            } else if (O0 != null) {
                sd0Var.o(O0);
                cg0Var.g(O0, sd0Var);
                str = O0.title;
                vub P0 = w1.P0(O0.id);
                int i4 = (P0 == null || (i4 = P0.participants_count) <= 0) ? O0.participants_count : i4;
                if (i4 > 0) {
                    M0 = ki6.H(',', "Members", i4);
                } else {
                    M0 = ki6.M0(2131743445, null);
                }
            } else {
                qzc b2 = w1.b2(Long.valueOf(j));
                if (b2 == null) {
                    str = "";
                } else {
                    sd0Var.p(b2);
                    cg0Var.g(b2, sd0Var);
                    str = n6f.r(b2);
                }
                M0 = ki6.M0(2131743445, null);
            }
        }
        j1b j1bVar = new j1b(activity);
        int i5 = aje.A6;
        boolean z4 = z2;
        boolean z5 = z3;
        j1bVar.setBackground(aje.W(aje.q1(0.06f, aje.u0(i5, wieVar)), 24, 24));
        j1bVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                ft1 ft1Var2 = ft1Var;
                switch (b) {
                    case 0:
                        yv1 yv1Var = ft1Var2.a;
                        yv1Var.r0.d();
                        if (yv1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", yv1Var.getUserConfig().e());
                            yv1Var.presentFragment(new zs6(bundle, null));
                            return;
                        }
                        boolean p02 = pe2.p0(yv1Var.e);
                        tub tubVar2 = yv1Var.e;
                        if (p02) {
                            yv1Var.presentFragment(ProfileActivity.m3(-tubVar2.linked_monoforum_id));
                            return;
                        } else if (tubVar2 != null) {
                            yv1Var.presentFragment(ProfileActivity.m3(-tubVar2.id));
                            return;
                        } else {
                            qzc qzcVar2 = yv1Var.f;
                            if (qzcVar2 != null) {
                                yv1Var.presentFragment(ProfileActivity.m3(qzcVar2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        yv1 yv1Var2 = ft1Var2.a;
                        r7 r7Var = yv1Var2.n0;
                        if (r7Var != null && yv1Var2.r0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.U;
                            if (o7Var != null) {
                                o7Var.O();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = yv1Var2.n0.getPopupLayout();
                            g16 L = g16.L(yv1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.P.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof j8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof a8) {
                                        a8 a8Var = (a8) childAt;
                                        CharSequence text = a8Var.getTextView().getText();
                                        if (a8Var.getIconResId() == 0) {
                                            drawable = a8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((a8Var.getTag() instanceof Integer) && ((Integer) a8Var.getTag()).intValue() == 29) {
                                            drawable2 = new pa9(2131623944, nm.M(24.0f), nm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        p7 p7Var = yv1Var2.x1;
                                        if (p7Var != null && a8Var == p7Var.j) {
                                            if (yv1Var2.getMessagesController().t2(yv1Var2.q6, yv1Var2.b(), null)) {
                                                L.b(a8Var.getIconResId(), text, new qo1(yv1Var2, (byte) 10), false);
                                            } else {
                                                L.b(a8Var.getIconResId(), text, new nj1(yv1Var2, L, (byte) 10), false);
                                            }
                                        } else if (a8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) a8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(a8Var.getIconResId(), drawable3, text, null, aje.z8, aje.y8, new fn1(yv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof pa9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof sa9) {
                                                        sa9 sa9Var = (sa9) a8Var2.getImageView();
                                                        sa9Var.setAnimation((pa9) drawable3);
                                                        sa9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(a8Var.getIconResId(), drawable2, text, null, aje.z8, aje.y8, new ep1(a8Var, (byte) 2));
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
        am8Var.addView(j1bVar, nqh.f(48.0f, -1, 51, nm.M(6.0f), i2 - nm.M(1.0f), nm.M(52.0f), 0));
        j1bVar.addView(cg0Var, nqh.f(40.0f, 40, 51, nm.M(6.0f), nm.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        int u02 = aje.u0(i5, wieVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u02, mode));
        imageView.setBackground(aje.d0(aje.q1(0.06f, aje.u0(i5, wieVar)), 1, -1));
        imageView.setContentDescription(ki6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                ft1 ft1Var2 = ft1Var;
                switch (b) {
                    case 0:
                        yv1 yv1Var = ft1Var2.a;
                        yv1Var.r0.d();
                        if (yv1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", yv1Var.getUserConfig().e());
                            yv1Var.presentFragment(new zs6(bundle, null));
                            return;
                        }
                        boolean p02 = pe2.p0(yv1Var.e);
                        tub tubVar2 = yv1Var.e;
                        if (p02) {
                            yv1Var.presentFragment(ProfileActivity.m3(-tubVar2.linked_monoforum_id));
                            return;
                        } else if (tubVar2 != null) {
                            yv1Var.presentFragment(ProfileActivity.m3(-tubVar2.id));
                            return;
                        } else {
                            qzc qzcVar2 = yv1Var.f;
                            if (qzcVar2 != null) {
                                yv1Var.presentFragment(ProfileActivity.m3(qzcVar2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        yv1 yv1Var2 = ft1Var2.a;
                        r7 r7Var = yv1Var2.n0;
                        if (r7Var != null && yv1Var2.r0 != null) {
                            r7Var.z();
                            o7 o7Var = r7Var.U;
                            if (o7Var != null) {
                                o7Var.O();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = yv1Var2.n0.getPopupLayout();
                            g16 L = g16.L(yv1Var2, view);
                            boolean z6 = true;
                            for (int i6 = 0; i6 < popupLayout.getItemsCount(); i6++) {
                                View childAt = popupLayout.P.getChildAt(i6);
                                if (childAt != null && childAt.getVisibility() == 0) {
                                    if (childAt instanceof j8) {
                                        if (!z6) {
                                            L.k();
                                            z6 = true;
                                        }
                                    } else if (childAt instanceof a8) {
                                        a8 a8Var = (a8) childAt;
                                        CharSequence text = a8Var.getTextView().getText();
                                        if (a8Var.getIconResId() == 0) {
                                            drawable = a8Var.getImageView().getDrawable();
                                        } else {
                                            drawable = null;
                                        }
                                        if ((a8Var.getTag() instanceof Integer) && ((Integer) a8Var.getTag()).intValue() == 29) {
                                            drawable2 = new pa9(2131623944, nm.M(24.0f), nm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        p7 p7Var = yv1Var2.x1;
                                        if (p7Var != null && a8Var == p7Var.j) {
                                            if (yv1Var2.getMessagesController().t2(yv1Var2.q6, yv1Var2.b(), null)) {
                                                L.b(a8Var.getIconResId(), text, new qo1(yv1Var2, (byte) 10), false);
                                            } else {
                                                L.b(a8Var.getIconResId(), text, new nj1(yv1Var2, L, (byte) 10), false);
                                            }
                                        } else if (a8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) a8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(a8Var.getIconResId(), drawable3, text, null, aje.z8, aje.y8, new fn1(yv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof pa9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof sa9) {
                                                        sa9 sa9Var = (sa9) a8Var2.getImageView();
                                                        sa9Var.setAnimation((pa9) drawable3);
                                                        sa9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(a8Var.getIconResId(), drawable2, text, null, aje.z8, aje.y8, new ep1(a8Var, (byte) 2));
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
        am8Var.addView(imageView, nqh.f(40.0f, 40, 53, 0, nm.M(3.0f) + i2, nm.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(nm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(aje.u0(i5, wieVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        j1bVar.addView(textView, nqh.f(-2.0f, -1, 51, nm.M(58.0f), nm.M(7.0f), nm.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = aje.s6;
        textView2.setTextColor(aje.u0(i6, wieVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        j1bVar.addView(textView2, nqh.f(-2.0f, -1, 51, nm.M(58.0f), nm.M(26.0f), nm.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = nm.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new gve(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232517);
        imageView2.setColorFilter(new PorterDuffColorFilter(aje.u0(i6, wieVar), mode));
        frameLayout.addView(imageView2, nqh.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(ki6.M0(2131745398, null));
        editText.setHintTextColor(aje.u0(i6, wieVar));
        editText.setTextColor(aje.u0(i5, wieVar));
        editText.addTextChangedListener(new h25(this, (byte) 29));
        frameLayout.addView(editText, nqh.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        am8Var.addView(frameLayout, nqh.f(48.0f, -1, 51, nm.M(12.0f) - M, (nm.M(56.0f) + i2) - M, nm.M(8.0f) - M, 0));
        kf9 kf9Var = new kf9(activity, wieVar);
        this.r = kf9Var;
        kf9Var.setLayoutManager(new tb6());
        kf9Var.setPadding(0, nm.M(4.0f), 0, nm.M(8.0f));
        kf9Var.setClipToPadding(false);
        kf9Var.setVerticalScrollBarEnabled(false);
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        h63 h63Var = h63.h;
        qe3Var.i = h63Var;
        qe3Var.n(350L);
        qe3Var.d = (short) 160;
        kf9Var.setItemAnimator(qe3Var);
        kf9Var.setSelectorRadius(nm.M(16.0f));
        kf9Var.setSelectorDrawableColor(aje.q1(0.06f, aje.u0(i5, wieVar)));
        ive iveVar = new ive(this);
        this.s = iveVar;
        kf9Var.setAdapter(iveVar);
        kf9Var.setOnItemClickListener(new k0(this, ft1Var, (byte) 22));
        kf9Var.setOnItemLongClickListener((af9) new dx9(this, ft1Var, (byte) 21));
        kf9Var.l(new hve(this, i, j));
        am8Var.addView(kf9Var, nqh.f(-1.0f, -1, 119, nm.M(8.0f), nm.M(100.0f) + i2, nm.M(8.0f), 0));
        qje qjeVar = new qje(activity, wieVar, (byte) 13);
        this.V = qjeVar;
        qjeVar.setLayoutManager(new tb6(0, false));
        qjeVar.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        qjeVar.setClipToPadding(false);
        qjeVar.setHorizontalScrollBarEnabled(false);
        qjeVar.setOverScrollMode(2);
        qe3 qe3Var2 = new qe3();
        qe3Var2.m = false;
        qe3Var2.C = false;
        qe3Var2.o(h63Var);
        qe3Var2.n(320L);
        qjeVar.setItemAnimator(qe3Var2);
        vc vcVar = new vc(this, (byte) 20);
        this.W = vcVar;
        qjeVar.setAdapter(vcVar);
        qjeVar.setOnItemClickListener(new i79(this, (byte) 28));
        qjeVar.setVisibility(8);
        am8Var.addView(qjeVar, nqh.f(36.0f, -1, 51, 0, nm.M(100.0f) + i2, 0, 0));
        int i7 = aje.X5;
        int u03 = aje.u0(i7, wieVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u03, ro2.p(u03, 0)}));
        am8Var.addView(view, nqh.f(nm.M(16.0f), -1, 51, 0, nm.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.J = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u03, ro2.p(u03, 0)}));
        am8Var.addView(view2, nqh.e(-1, 24, 87));
        this.I = view;
        o();
        if (j > 0) {
            qzcVar = gj7.w1(i).b2(Long.valueOf(j));
        } else {
            qzcVar = null;
        }
        if (!z4 && !z5 && ((O0 != null && pe2.w(15, O0)) || n6f.x(qzcVar))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(nm.M(25.0f));
            gradientDrawable.setColor(ro2.p(u03, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(nm.M(2.0f));
            frameLayout2.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(nm.o());
            int i8 = aje.Bi;
            textView3.setTextColor(aje.u0(i8, wieVar));
            textView3.setText(ki6.M0(2131747885, null));
            textView3.setGravity(17);
            textView3.setPadding(nm.M(20.0f), 0, nm.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(nm.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231183).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(aje.u0(i8, wieVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(aje.Z(nm.M(22.0f), aje.u0(aje.xi, wieVar)));
            cxh.a(textView3);
            textView3.setOnClickListener(new lde(this, ft1Var, (byte) 5));
            frameLayout2.addView(textView3, nqh.c(44.0f, -2));
            am8Var.addView(frameLayout2, nqh.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.H = frameLayout2;
        }
        am8Var.setBackgroundColor(aje.u0(i7, wieVar));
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
        ofFloat.addUpdateListener(new bve(this, (byte) 1));
        this.e0.addListener(new fve(this, (byte) 0));
        this.e0.setDuration(320L);
        this.e0.setInterpolator(h63.h);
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
        ofFloat.addUpdateListener(new bve(this, (byte) 2));
        this.N.addListener(new fve(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > nm.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.N.setDuration(j);
        this.N.setInterpolator(h63.h);
        this.N.start();
    }

    public final void b(float f) {
        qje qjeVar = this.V;
        int childCount = qjeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qjeVar.getChildAt(i);
            float V1 = nm.V1(0.6f, 1.0f, f);
            childAt.setScaleX(V1);
            childAt.setScaleY(V1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        dve dveVar = this.S;
        if (dveVar != null) {
            nm.r(dveVar);
            this.S = null;
        }
        if (this.R != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.R, true);
            this.R = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        nm.x1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.z5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == yv7.m3) {
            if (this.d) {
                n();
            }
        } else if (i == yv7.r4) {
            nm.e0(this.r, new ao0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int q1 = aje.q1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(q1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        ft1 ft1Var = this.f;
        if (ft1Var != null && this.y > 0.0f) {
            ft1Var.a.I6(canvas);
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

    public final TLObject e(jve jveVar) {
        long n;
        gj7 w1 = gj7.w1(this.a);
        r1a r1aVar = jveVar.b;
        if (r1aVar != null) {
            n = r1aVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = jveVar.a;
            if (tL_forumTopic != null && this.c) {
                n = fj3.n(tL_forumTopic.from_id);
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
        gj7 w1 = gj7.w1(i);
        if (j == b6f.h(i).e()) {
            return ki6.M0(2131747937, null);
        }
        if (j == 2666000) {
            return ki6.M0(2131754205, null);
        }
        if (j >= 0) {
            return n6f.r(w1.b2(Long.valueOf(j)));
        }
        tub O0 = w1.O0(Long.valueOf(-j));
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
            tte tteVar = gj7.w1(this.a).m4;
            long j2 = -this.b;
            ste steVar = this.T;
            cve cveVar = new cve(this, str, j, bool);
            tteVar.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.peer = tteVar.getMessagesController().n1(-j2);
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
            if (steVar != null) {
                tLMethod.offset_date = steVar.a;
                tLMethod.offset_id = steVar.b;
                tLMethod.offset_topic = steVar.c;
            }
            tLMethod.limit = 50;
            this.R = tteVar.getConnectionsManager().sendRequest(tLMethod, new xe7(tteVar, j2, cveVar, (byte) 19));
        }
    }

    public final boolean k(jve jveVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = jveVar.a;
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
        dve dveVar = new dve(this, (byte) 0);
        this.S = dveVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        nm.i3(dveVar, j);
    }

    public final boolean m(jve jveVar) {
        String str;
        r1a r1aVar = jveVar.b;
        String str2 = "";
        if (r1aVar != null) {
            String f = f(r1aVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(jveVar);
            if (e instanceof qzc) {
                str2 = n6f.r((qzc) e);
            } else if (e instanceof tub) {
                str2 = ((tub) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = jveVar.a;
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
        ive iveVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && iveVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = iveVar.c;
        String str4 = iveVar.d;
        nve nveVar = iveVar.e;
        long j = nveVar.b;
        int i = nveVar.a;
        String str5 = nveVar.P;
        boolean z5 = nveVar.d;
        if (TextUtils.equals(str4, str5) && nveVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        iveVar.d = nveVar.P;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            m = null;
        } else {
            f = 0.0f;
            z2 = z;
            m = gj7.w1(i).m4.m(-j);
        }
        if (!z5) {
            vc vcVar = nveVar.W;
            ArrayList arrayList4 = nveVar.a0;
            if (nveVar.g()) {
                f2 = f;
                arrayList = (ArrayList) gj7.w1(i).m4.f.f(-j);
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
            if (nveVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && nveVar.h()) {
                nveVar.b0 = 0L;
                str = null;
                nveVar.c0 = null;
                nveVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && nveVar.d0 > f2) {
                ka kaVar = new ka(arrayList7, arrayList5);
                z4 = true;
                s2f.b(kaVar, true).c(vcVar);
            } else {
                z4 = true;
                vcVar.f();
            }
            nveVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(nveVar.P) && !nveVar.h()) {
            arrayList2.add(new jve(nveVar));
        }
        if (z3) {
            ArrayList arrayList8 = gj7.w1(i).J1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                jve jveVar = new jve(nveVar);
                jveVar.b = (r1a) obj4;
                if (!TextUtils.isEmpty(nveVar.P) && !nveVar.m(jveVar)) {
                    TLObject e = nveVar.e(jveVar);
                    if (e instanceof qzc) {
                        str3 = n6f.p((qzc) e);
                    } else if (e instanceof tub) {
                        str3 = pe2.K((tub) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(nveVar.P)) {
                    }
                }
                arrayList2.add(jveVar);
            }
            iveVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (m != null) {
                int size3 = m.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = m.get(i5);
                    i5++;
                    jve jveVar2 = new jve(nveVar);
                    jveVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(nveVar.P) && !nveVar.m(jveVar2)) {
                        TLObject e2 = nveVar.e(jveVar2);
                        if (e2 instanceof qzc) {
                            str2 = n6f.p((qzc) e2);
                        } else if (e2 instanceof tub) {
                            str2 = pe2.K((tub) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(nveVar.P)) {
                        }
                    }
                    if (nveVar.k(jveVar2)) {
                        arrayList2.add(jveVar2);
                        hashSet.add(Long.valueOf(jveVar2.a()));
                    }
                }
            }
            if (nveVar.i()) {
                ArrayList arrayList9 = nveVar.Q;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    jve jveVar3 = new jve(nveVar);
                    jveVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (nveVar.k(jveVar3) && hashSet.add(Long.valueOf(jveVar3.a()))) {
                        arrayList2.add(jveVar3);
                    }
                }
            }
            iveVar.E(arrayList3, z7);
        }
        this.r.post(new dve(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.I;
        if (view2 != null && (view = this.J) != null) {
            kf9 kf9Var = this.r;
            view2.setAlpha(Utilities.i(kf9Var.computeVerticalScrollOffset() / nm.M(16.0f), 1.0f, 0.0f));
            if (this.H != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((kf9Var.computeVerticalScrollRange() - kf9Var.computeVerticalScrollOffset()) - kf9Var.computeVerticalScrollExtent()) / nm.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        yv7.f(i).a(this, yv7.z5);
        yv7.f(i).a(this, 2);
        yv7.f(i).a(this, yv7.m3);
        yv7.e().a(this, yv7.r4);
        if (g()) {
            tte tteVar = gj7.w1(i).m4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = tteVar.n;
            long j2 = -j;
            if (!tteVar.getMessagesController().F2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - tteVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                ?? tLMethod = new TLMethod();
                tLMethod.peer = tteVar.getMessagesController().n1(j2);
                tLMethod.limit = 1;
                tteVar.getConnectionsManager().sendRequest(tLMethod, new vw2(tteVar, j, (byte) 8));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        yv7.f(i).n(this, yv7.z5);
        yv7.f(i).n(this, 2);
        yv7.f(i).n(this, yv7.m3);
        yv7.e().n(this, yv7.r4);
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
        WeakHashMap weakHashMap = fef.a;
        g0g a = ydf.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.K) {
            this.K = i5;
            kf9 kf9Var = this.r;
            View view = this.J;
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = nm.M(8.0f) + i5;
                view.getLayoutParams().height = nm.M(64.0f) + i5;
                kf9Var.setPadding(0, nm.M(4.0f), 0, nm.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = nm.M(24.0f) + i5;
                kf9Var.setPadding(0, nm.M(4.0f), 0, nm.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        yv1 yv1Var;
        r7 y7;
        a aVar;
        WeakHashMap weakHashMap = fef.a;
        g0g a = ydf.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = nm.J0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.L;
        am8 am8Var = this.h;
        if (i3 != i5) {
            this.L = i3;
            am8Var.getLayoutParams().width = getPanelWidth();
            am8Var.setPadding(0, 0, i3, 0);
            am8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        ft1 ft1Var = this.f;
        if (ft1Var != null && (y7 = (yv1Var = ft1Var.a).y7()) != null) {
            aVar = ((e) yv1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((y7.getWidth() / 2.0f) + (y7.getX() + ((View) y7.getParent()).getX()))) + nm.M(31.0f));
        }
        int max = Math.max(nm.M(200.0f), Math.min(nm.M(288.0f), (size - this.L) - i4));
        if (max != this.M) {
            this.M = max;
            am8Var.getLayoutParams().width = getPanelWidth();
            am8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nve.onTouchEvent(android.view.MotionEvent):boolean");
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
                ofFloat.addUpdateListener(new bve(this, (byte) 0));
                this.n0.addListener(new fve(this, (byte) 1));
                this.n0.setDuration(320L);
                this.n0.setInterpolator(h63.h);
                this.n0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.f0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        ft1 ft1Var = this.f;
        if (ft1Var != null) {
            ft1Var.a.q1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= nm.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            nm.x1(this.w);
        }
    }
}
