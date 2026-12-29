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
public final class rye extends FrameLayout implements ax7 {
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
    public hye S;
    public vwe T;
    public boolean U;
    public final ome V;
    public final vc W;
    public final int a;
    public final ArrayList a0;
    public final long b;
    public long b0;
    public final boolean c;
    public Boolean c0;
    public final boolean d;
    public float d0;
    public final ule e;
    public ValueAnimator e0;
    public final ht1 f;
    public boolean f0;
    public float g0;
    public final sn8 h;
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
    public final ch9 r;
    public final TextPaint r0;
    public final mye s;
    public final TextPaint s0;
    public final TextPaint t0;
    public final EditText w;
    public final Paint x;
    public float y;

    public rye(Activity activity, int i, long j, ule uleVar, final ht1 ht1Var) {
        super(activity);
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        String str;
        String M0;
        bxb bxbVar;
        k2d k2dVar;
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
        y69.o(textPaint5, nm.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = uleVar;
        this.f = ht1Var;
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
        boolean p0 = qe2.p0(O0);
        this.c = p0;
        if (j == t9f.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        sn8 sn8Var = new sn8(activity, (byte) 24);
        this.h = sn8Var;
        sn8Var.setElevation(nm.M(9.0f));
        sn8Var.setOutlineProvider(new hk((byte) 22));
        sn8Var.setClipToOutline(true);
        sn8Var.setOnTouchListener(new r52((byte) 28));
        addView(sn8Var, euh.e(288, -1, 53));
        int i3 = nm.m;
        mk7 w1 = mk7.w1(i);
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(20.0f));
        sd0 sd0Var = new sd0((ule) null);
        if (z) {
            sd0Var.f(1);
            sd0Var.p = 0.75f;
            cg0Var.setImageDrawable(sd0Var);
            String M02 = fj6.M0(2131745430, null);
            i2 = i3;
            M0 = fj6.G(w1.J1().j.size(), "Chats", new Object[0]);
            z2 = p0;
            z3 = z;
            str = M02;
        } else {
            i2 = i3;
            z2 = p0;
            z3 = z;
            if (p0) {
                if (O0 != null) {
                    bxbVar = w1.O0(Long.valueOf(O0.linked_monoforum_id));
                } else {
                    bxbVar = null;
                }
                bxbVar = bxbVar == null ? O0 : bxbVar;
                if (bxbVar == null) {
                    str = "";
                } else {
                    sd0Var.o(bxbVar);
                    cg0Var.g(bxbVar, sd0Var);
                    str = bxbVar.title;
                }
                M0 = fj6.M0(2131743398, null);
            } else if (O0 != null) {
                sd0Var.o(O0);
                cg0Var.g(O0, sd0Var);
                str = O0.title;
                dxb P0 = w1.P0(O0.id);
                int i4 = (P0 == null || (i4 = P0.participants_count) <= 0) ? O0.participants_count : i4;
                if (i4 > 0) {
                    M0 = fj6.H(',', "Members", i4);
                } else {
                    M0 = fj6.M0(2131743411, null);
                }
            } else {
                k2d b2 = w1.b2(Long.valueOf(j));
                if (b2 == null) {
                    str = "";
                } else {
                    sd0Var.p(b2);
                    cg0Var.g(b2, sd0Var);
                    str = faf.r(b2);
                }
                M0 = fj6.M0(2131743411, null);
            }
        }
        c3b c3bVar = new c3b(activity);
        int i5 = yle.A6;
        boolean z4 = z2;
        boolean z5 = z3;
        c3bVar.setBackground(yle.W(yle.q1(0.06f, yle.u0(i5, uleVar)), 24, 24));
        c3bVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                ht1 ht1Var2 = ht1Var;
                switch (b) {
                    case 0:
                        yv1 yv1Var = ht1Var2.a;
                        yv1Var.r0.d();
                        if (yv1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", yv1Var.getUserConfig().e());
                            yv1Var.presentFragment(new gu6(bundle, null));
                            return;
                        }
                        boolean p02 = qe2.p0(yv1Var.e);
                        bxb bxbVar2 = yv1Var.e;
                        if (p02) {
                            yv1Var.presentFragment(ProfileActivity.m3(-bxbVar2.linked_monoforum_id));
                            return;
                        } else if (bxbVar2 != null) {
                            yv1Var.presentFragment(ProfileActivity.m3(-bxbVar2.id));
                            return;
                        } else {
                            k2d k2dVar2 = yv1Var.f;
                            if (k2dVar2 != null) {
                                yv1Var.presentFragment(ProfileActivity.m3(k2dVar2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        yv1 yv1Var2 = ht1Var2.a;
                        r7 r7Var = yv1Var2.n0;
                        if (r7Var != null && yv1Var2.r0 != null) {
                            r7Var.A();
                            o7 o7Var = r7Var.U;
                            if (o7Var != null) {
                                o7Var.O();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = yv1Var2.n0.getPopupLayout();
                            h16 L = h16.L(yv1Var2, view);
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
                                            drawable2 = new ic9(2131623944, nm.M(24.0f), nm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        p7 p7Var = yv1Var2.x1;
                                        if (p7Var != null && a8Var == p7Var.j) {
                                            if (yv1Var2.getMessagesController().t2(yv1Var2.q6, yv1Var2.b(), null)) {
                                                L.b(a8Var.getIconResId(), text, new so1(yv1Var2, (byte) 10), false);
                                            } else {
                                                L.b(a8Var.getIconResId(), text, new oj1(yv1Var2, L, (byte) 11), false);
                                            }
                                        } else if (a8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) a8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(a8Var.getIconResId(), drawable3, text, null, yle.z8, yle.y8, new gn1(yv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof ic9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof lc9) {
                                                        lc9 lc9Var = (lc9) a8Var2.getImageView();
                                                        lc9Var.setAnimation((ic9) drawable3);
                                                        lc9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(a8Var.getIconResId(), drawable2, text, null, yle.z8, yle.y8, new jp1(a8Var, (byte) 2));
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
        sn8Var.addView(c3bVar, euh.f(48.0f, -1, 51, nm.M(6.0f), i2 - nm.M(1.0f), nm.M(52.0f), 0));
        c3bVar.addView(cg0Var, euh.f(40.0f, 40, 51, nm.M(6.0f), nm.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        int u02 = yle.u0(i5, uleVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u02, mode));
        imageView.setBackground(yle.d0(yle.q1(0.06f, yle.u0(i5, uleVar)), 1, -1));
        imageView.setContentDescription(fj6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                ht1 ht1Var2 = ht1Var;
                switch (b) {
                    case 0:
                        yv1 yv1Var = ht1Var2.a;
                        yv1Var.r0.d();
                        if (yv1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", yv1Var.getUserConfig().e());
                            yv1Var.presentFragment(new gu6(bundle, null));
                            return;
                        }
                        boolean p02 = qe2.p0(yv1Var.e);
                        bxb bxbVar2 = yv1Var.e;
                        if (p02) {
                            yv1Var.presentFragment(ProfileActivity.m3(-bxbVar2.linked_monoforum_id));
                            return;
                        } else if (bxbVar2 != null) {
                            yv1Var.presentFragment(ProfileActivity.m3(-bxbVar2.id));
                            return;
                        } else {
                            k2d k2dVar2 = yv1Var.f;
                            if (k2dVar2 != null) {
                                yv1Var.presentFragment(ProfileActivity.m3(k2dVar2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        yv1 yv1Var2 = ht1Var2.a;
                        r7 r7Var = yv1Var2.n0;
                        if (r7Var != null && yv1Var2.r0 != null) {
                            r7Var.A();
                            o7 o7Var = r7Var.U;
                            if (o7Var != null) {
                                o7Var.O();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = yv1Var2.n0.getPopupLayout();
                            h16 L = h16.L(yv1Var2, view);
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
                                            drawable2 = new ic9(2131623944, nm.M(24.0f), nm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        p7 p7Var = yv1Var2.x1;
                                        if (p7Var != null && a8Var == p7Var.j) {
                                            if (yv1Var2.getMessagesController().t2(yv1Var2.q6, yv1Var2.b(), null)) {
                                                L.b(a8Var.getIconResId(), text, new so1(yv1Var2, (byte) 10), false);
                                            } else {
                                                L.b(a8Var.getIconResId(), text, new oj1(yv1Var2, L, (byte) 11), false);
                                            }
                                        } else if (a8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) a8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(a8Var.getIconResId(), drawable3, text, null, yle.z8, yle.y8, new gn1(yv1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof ic9) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof a8) {
                                                    a8 a8Var2 = (a8) childAt2;
                                                    if (a8Var2.getImageView() instanceof lc9) {
                                                        lc9 lc9Var = (lc9) a8Var2.getImageView();
                                                        lc9Var.setAnimation((ic9) drawable3);
                                                        lc9Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(a8Var.getIconResId(), drawable2, text, null, yle.z8, yle.y8, new jp1(a8Var, (byte) 2));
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
        sn8Var.addView(imageView, euh.f(40.0f, 40, 53, 0, nm.M(3.0f) + i2, nm.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(nm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(yle.u0(i5, uleVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        c3bVar.addView(textView, euh.f(-2.0f, -1, 51, nm.M(58.0f), nm.M(7.0f), nm.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = yle.s6;
        textView2.setTextColor(yle.u0(i6, uleVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        c3bVar.addView(textView2, euh.f(-2.0f, -1, 51, nm.M(58.0f), nm.M(26.0f), nm.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = nm.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new kye(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232517);
        imageView2.setColorFilter(new PorterDuffColorFilter(yle.u0(i6, uleVar), mode));
        frameLayout.addView(imageView2, euh.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(fj6.M0(2131745365, null));
        editText.setHintTextColor(yle.u0(i6, uleVar));
        editText.setTextColor(yle.u0(i5, uleVar));
        editText.addTextChangedListener(new i25(this, (byte) 29));
        frameLayout.addView(editText, euh.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        sn8Var.addView(frameLayout, euh.f(48.0f, -1, 51, nm.M(12.0f) - M, (nm.M(56.0f) + i2) - M, nm.M(8.0f) - M, 0));
        ch9 ch9Var = new ch9(activity, uleVar);
        this.r = ch9Var;
        ch9Var.setLayoutManager(new xb6());
        ch9Var.setPadding(0, nm.M(4.0f), 0, nm.M(8.0f));
        ch9Var.setClipToPadding(false);
        ch9Var.setVerticalScrollBarEnabled(false);
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        i63 i63Var = i63.h;
        re3Var.i = i63Var;
        re3Var.n(350L);
        re3Var.d = (short) 160;
        ch9Var.setItemAnimator(re3Var);
        ch9Var.setSelectorRadius(nm.M(16.0f));
        ch9Var.setSelectorDrawableColor(yle.q1(0.06f, yle.u0(i5, uleVar)));
        mye myeVar = new mye(this);
        this.s = myeVar;
        ch9Var.setAdapter(myeVar);
        ch9Var.setOnItemClickListener(new k0(this, ht1Var, (byte) 22));
        ch9Var.setOnItemLongClickListener((sg9) new hv9(this, ht1Var, (byte) 22));
        ch9Var.l(new lye(this, i, j));
        sn8Var.addView(ch9Var, euh.f(-1.0f, -1, 119, nm.M(8.0f), nm.M(100.0f) + i2, nm.M(8.0f), 0));
        ome omeVar = new ome(activity, uleVar, (byte) 13);
        this.V = omeVar;
        omeVar.setLayoutManager(new xb6(0, false));
        omeVar.setPadding(nm.M(9.0f), 0, nm.M(9.0f), 0);
        omeVar.setClipToPadding(false);
        omeVar.setHorizontalScrollBarEnabled(false);
        omeVar.setOverScrollMode(2);
        re3 re3Var2 = new re3();
        re3Var2.m = false;
        re3Var2.C = false;
        re3Var2.o(i63Var);
        re3Var2.n(320L);
        omeVar.setItemAnimator(re3Var2);
        vc vcVar = new vc(this, (byte) 20);
        this.W = vcVar;
        omeVar.setAdapter(vcVar);
        omeVar.setOnItemClickListener(new c99(this, (byte) 28));
        omeVar.setVisibility(8);
        sn8Var.addView(omeVar, euh.f(36.0f, -1, 51, 0, nm.M(100.0f) + i2, 0, 0));
        int i7 = yle.X5;
        int u03 = yle.u0(i7, uleVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u03, so2.p(u03, 0)}));
        sn8Var.addView(view, euh.f(nm.M(16.0f), -1, 51, 0, nm.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.J = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u03, so2.p(u03, 0)}));
        sn8Var.addView(view2, euh.e(-1, 24, 87));
        this.I = view;
        o();
        if (j > 0) {
            k2dVar = mk7.w1(i).b2(Long.valueOf(j));
        } else {
            k2dVar = null;
        }
        if (!z4 && !z5 && ((O0 != null && qe2.w(15, O0)) || faf.x(k2dVar))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(nm.M(25.0f));
            gradientDrawable.setColor(so2.p(u03, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(nm.M(2.0f));
            frameLayout2.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(nm.o());
            int i8 = yle.Bi;
            textView3.setTextColor(yle.u0(i8, uleVar));
            textView3.setText(fj6.M0(2131747852, null));
            textView3.setGravity(17);
            textView3.setPadding(nm.M(20.0f), 0, nm.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(nm.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231183).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(yle.u0(i8, uleVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(yle.Z(nm.M(22.0f), yle.u0(yle.xi, uleVar)));
            u0i.a(textView3);
            textView3.setOnClickListener(new hge(this, ht1Var, (byte) 5));
            frameLayout2.addView(textView3, euh.c(44.0f, -2));
            sn8Var.addView(frameLayout2, euh.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.H = frameLayout2;
        }
        sn8Var.setBackgroundColor(yle.u0(i7, uleVar));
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
        ofFloat.addUpdateListener(new eye(this, (byte) 1));
        this.e0.addListener(new jye(this, (byte) 0));
        this.e0.setDuration(320L);
        this.e0.setInterpolator(i63.h);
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
        ofFloat.addUpdateListener(new eye(this, (byte) 2));
        this.N.addListener(new jye(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > nm.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.N.setDuration(j);
        this.N.setInterpolator(i63.h);
        this.N.start();
    }

    public final void b(float f) {
        ome omeVar = this.V;
        int childCount = omeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = omeVar.getChildAt(i);
            float V1 = nm.V1(0.6f, 1.0f, f);
            childAt.setScaleX(V1);
            childAt.setScaleY(V1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        hye hyeVar = this.S;
        if (hyeVar != null) {
            nm.r(hyeVar);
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
        if (i == ex7.z5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == ex7.m3) {
            if (this.d) {
                n();
            }
        } else if (i == ex7.r4) {
            nm.e0(this.r, new ao0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int q1 = yle.q1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(q1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        ht1 ht1Var = this.f;
        if (ht1Var != null && this.y > 0.0f) {
            ht1Var.a.I6(canvas);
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

    public final TLObject e(nye nyeVar) {
        long n;
        mk7 w1 = mk7.w1(this.a);
        m3a m3aVar = nyeVar.b;
        if (m3aVar != null) {
            n = m3aVar.a;
        } else {
            TLRPC.TL_forumTopic tL_forumTopic = nyeVar.a;
            if (tL_forumTopic != null && this.c) {
                n = gj3.n(tL_forumTopic.from_id);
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
        mk7 w1 = mk7.w1(i);
        if (j == t9f.h(i).e()) {
            return fj6.M0(2131747904, null);
        }
        if (j == 2666000) {
            return fj6.M0(2131754205, null);
        }
        if (j >= 0) {
            return faf.r(w1.b2(Long.valueOf(j)));
        }
        bxb O0 = w1.O0(Long.valueOf(-j));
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
            wwe wweVar = mk7.w1(this.a).m4;
            long j2 = -this.b;
            vwe vweVar = this.T;
            gye gyeVar = new gye(this, str, j, bool);
            wweVar.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.peer = wweVar.getMessagesController().n1(-j2);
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
            if (vweVar != null) {
                tLMethod.offset_date = vweVar.a;
                tLMethod.offset_id = vweVar.b;
                tLMethod.offset_topic = vweVar.c;
            }
            tLMethod.limit = 50;
            this.R = wweVar.getConnectionsManager().sendRequest(tLMethod, new eg7(wweVar, j2, gyeVar, (byte) 19));
        }
    }

    public final boolean k(nye nyeVar) {
        if (h()) {
            TLRPC.TL_forumTopic tL_forumTopic = nyeVar.a;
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
        hye hyeVar = new hye(this, (byte) 0);
        this.S = hyeVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        nm.i3(hyeVar, j);
    }

    public final boolean m(nye nyeVar) {
        String str;
        m3a m3aVar = nyeVar.b;
        String str2 = "";
        if (m3aVar != null) {
            String f = f(m3aVar.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(nyeVar);
            if (e instanceof k2d) {
                str2 = faf.r((k2d) e);
            } else if (e instanceof bxb) {
                str2 = ((bxb) e).title;
            } else {
                TLRPC.TL_forumTopic tL_forumTopic = nyeVar.a;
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
        mye myeVar = this.s;
        if (visibility != 0 && this.y <= 0.0f && myeVar.c.size() > 0) {
            return;
        }
        ArrayList arrayList2 = myeVar.c;
        String str4 = myeVar.d;
        rye ryeVar = myeVar.e;
        long j = ryeVar.b;
        int i = ryeVar.a;
        String str5 = ryeVar.P;
        boolean z5 = ryeVar.d;
        if (TextUtils.equals(str4, str5) && ryeVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        myeVar.d = ryeVar.P;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            m = null;
        } else {
            f = 0.0f;
            z2 = z;
            m = mk7.w1(i).m4.m(-j);
        }
        if (!z5) {
            vc vcVar = ryeVar.W;
            ArrayList arrayList4 = ryeVar.a0;
            if (ryeVar.g()) {
                f2 = f;
                arrayList = (ArrayList) mk7.w1(i).m4.f.f(-j);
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
            if (ryeVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && ryeVar.h()) {
                ryeVar.b0 = 0L;
                str = null;
                ryeVar.c0 = null;
                ryeVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && ryeVar.d0 > f2) {
                ka kaVar = new ka(arrayList7, arrayList5);
                z4 = true;
                p88.a(kaVar, true).c(vcVar);
            } else {
                z4 = true;
                vcVar.f();
            }
            ryeVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(ryeVar.P) && !ryeVar.h()) {
            arrayList2.add(new nye(ryeVar));
        }
        if (z3) {
            ArrayList arrayList8 = mk7.w1(i).J1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                nye nyeVar = new nye(ryeVar);
                nyeVar.b = (m3a) obj4;
                if (!TextUtils.isEmpty(ryeVar.P) && !ryeVar.m(nyeVar)) {
                    TLObject e = ryeVar.e(nyeVar);
                    if (e instanceof k2d) {
                        str3 = faf.p((k2d) e);
                    } else if (e instanceof bxb) {
                        str3 = qe2.K((bxb) e, false);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(ryeVar.P)) {
                    }
                }
                arrayList2.add(nyeVar);
            }
            myeVar.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (m != null) {
                int size3 = m.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = m.get(i5);
                    i5++;
                    nye nyeVar2 = new nye(ryeVar);
                    nyeVar2.a = (TLRPC.TL_forumTopic) obj5;
                    if (!TextUtils.isEmpty(ryeVar.P) && !ryeVar.m(nyeVar2)) {
                        TLObject e2 = ryeVar.e(nyeVar2);
                        if (e2 instanceof k2d) {
                            str2 = faf.p((k2d) e2);
                        } else if (e2 instanceof bxb) {
                            str2 = qe2.K((bxb) e2, false);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(ryeVar.P)) {
                        }
                    }
                    if (ryeVar.k(nyeVar2)) {
                        arrayList2.add(nyeVar2);
                        hashSet.add(Long.valueOf(nyeVar2.a()));
                    }
                }
            }
            if (ryeVar.i()) {
                ArrayList arrayList9 = ryeVar.Q;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    nye nyeVar3 = new nye(ryeVar);
                    nyeVar3.a = (TLRPC.TL_forumTopic) obj6;
                    if (ryeVar.k(nyeVar3) && hashSet.add(Long.valueOf(nyeVar3.a()))) {
                        arrayList2.add(nyeVar3);
                    }
                }
            }
            myeVar.E(arrayList3, z7);
        }
        this.r.post(new hye(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.I;
        if (view2 != null && (view = this.J) != null) {
            ch9 ch9Var = this.r;
            view2.setAlpha(Utilities.i(ch9Var.computeVerticalScrollOffset() / nm.M(16.0f), 1.0f, 0.0f));
            if (this.H != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((ch9Var.computeVerticalScrollRange() - ch9Var.computeVerticalScrollOffset()) - ch9Var.computeVerticalScrollExtent()) / nm.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ex7.f(i).a(this, ex7.z5);
        ex7.f(i).a(this, 2);
        ex7.f(i).a(this, ex7.m3);
        ex7.e().a(this, ex7.r4);
        if (g()) {
            wwe wweVar = mk7.w1(i).m4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = wweVar.n;
            long j2 = -j;
            if (!wweVar.getMessagesController().F2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - wweVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                ?? tLMethod = new TLMethod();
                tLMethod.peer = wweVar.getMessagesController().n1(j2);
                tLMethod.limit = 1;
                wweVar.getConnectionsManager().sendRequest(tLMethod, new ww2(wweVar, j, (byte) 9));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ex7.f(i).n(this, ex7.z5);
        ex7.f(i).n(this, 2);
        ex7.f(i).n(this, ex7.m3);
        ex7.e().n(this, ex7.r4);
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
        WeakHashMap weakHashMap = cif.a;
        b4g a = vhf.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.K) {
            this.K = i5;
            ch9 ch9Var = this.r;
            View view = this.J;
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = nm.M(8.0f) + i5;
                view.getLayoutParams().height = nm.M(64.0f) + i5;
                ch9Var.setPadding(0, nm.M(4.0f), 0, nm.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = nm.M(24.0f) + i5;
                ch9Var.setPadding(0, nm.M(4.0f), 0, nm.M(8.0f) + i5);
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
        WeakHashMap weakHashMap = cif.a;
        b4g a = vhf.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = nm.J0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.L;
        sn8 sn8Var = this.h;
        if (i3 != i5) {
            this.L = i3;
            sn8Var.getLayoutParams().width = getPanelWidth();
            sn8Var.setPadding(0, 0, i3, 0);
            sn8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        ht1 ht1Var = this.f;
        if (ht1Var != null && (y7 = (yv1Var = ht1Var.a).y7()) != null) {
            aVar = ((e) yv1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((y7.getWidth() / 2.0f) + (y7.getX() + ((View) y7.getParent()).getX()))) + nm.M(31.0f));
        }
        int max = Math.max(nm.M(200.0f), Math.min(nm.M(288.0f), (size - this.L) - i4));
        if (max != this.M) {
            this.M = max;
            sn8Var.getLayoutParams().width = getPanelWidth();
            sn8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rye.onTouchEvent(android.view.MotionEvent):boolean");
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
                ofFloat.addUpdateListener(new eye(this, (byte) 0));
                this.n0.addListener(new jye(this, (byte) 1));
                this.n0.setDuration(320L);
                this.n0.setInterpolator(i63.h);
                this.n0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.f0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        ht1 ht1Var = this.f;
        if (ht1Var != null) {
            ht1Var.a.q1.invalidate();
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
