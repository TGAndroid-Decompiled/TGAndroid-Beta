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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class b7f extends FrameLayout implements ss7 {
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
    public s6f S;
    public q5f T;
    public boolean U;
    public final pve V;
    public final xc W;
    public final int a;
    public final ArrayList a0;
    public final long b;
    public long b0;
    public final boolean c;
    public Boolean c0;
    public final boolean d;
    public float d0;
    public final wue e;
    public ValueAnimator e0;
    public final gr1 f;
    public boolean f0;
    public float g0;
    public final yi8 h;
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
    public final rb9 r;
    public final TextPaint r0;
    public final rq0 s;
    public final TextPaint s0;
    public final TextPaint t0;
    public final EditText w;
    public final Paint x;
    public float y;

    public b7f(Activity activity, int i, long j, wue wueVar, final gr1 gr1Var) {
        super(activity);
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        String str;
        String M0;
        iqb iqbVar;
        s8d s8dVar;
        this.x = new Paint();
        this.K = -1;
        this.M = pm.M(288.0f);
        this.P = "";
        this.Q = new ArrayList();
        this.a0 = new ArrayList();
        TextPaint textPaint = new TextPaint(1);
        this.o0 = textPaint;
        textPaint.setTextSize(pm.M(13.0f));
        textPaint.setTypeface(pm.o());
        this.p0 = new HashMap();
        TextPaint textPaint2 = new TextPaint(1);
        this.q0 = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.r0 = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        this.s0 = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        this.t0 = textPaint5;
        textPaint2.setTextSize(pm.M(16.0f));
        textPaint2.setTypeface(pm.o());
        textPaint3.setTextSize(pm.M(13.0f));
        textPaint4.setTextSize(pm.M(15.0f));
        dd8.n(textPaint5, pm.M(12.0f));
        this.a = i;
        this.b = j;
        this.e = wueVar;
        this.f = gr1Var;
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
        boolean p0 = gd2.p0(O0);
        this.c = p0;
        if (j == zhf.h(i).e()) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        setWillNotDraw(false);
        yi8 yi8Var = new yi8(activity, (byte) 24);
        this.h = yi8Var;
        yi8Var.setElevation(pm.M(9.0f));
        yi8Var.setOutlineProvider(new jk((byte) 22));
        yi8Var.setClipToOutline(true);
        yi8Var.setOnTouchListener(new n42((byte) 28));
        addView(yi8Var, g2i.e(288, -1, 53));
        int i3 = pm.m;
        gg7 w1 = gg7.w1(i);
        wf0 wf0Var = new wf0(activity);
        wf0Var.setRoundRadius(pm.M(20.0f));
        nd0 nd0Var = new nd0((wue) null);
        if (z) {
            nd0Var.f(1);
            nd0Var.p = 0.75f;
            wf0Var.setImageDrawable(nd0Var);
            String M02 = rf6.M0(2131745430, null);
            i2 = i3;
            M0 = rf6.G(w1.J1().j.size(), "Chats", new Object[0]);
            z2 = p0;
            z3 = z;
            str = M02;
        } else {
            i2 = i3;
            z2 = p0;
            z3 = z;
            if (p0) {
                if (O0 != null) {
                    iqbVar = w1.O0(Long.valueOf(O0.linked_monoforum_id));
                } else {
                    iqbVar = null;
                }
                iqbVar = iqbVar == null ? O0 : iqbVar;
                if (iqbVar == null) {
                    str = "";
                } else {
                    nd0Var.o(iqbVar);
                    wf0Var.g(iqbVar, nd0Var);
                    str = iqbVar.title;
                }
                M0 = rf6.M0(2131743396, null);
            } else if (O0 != null) {
                nd0Var.o(O0);
                wf0Var.g(O0, nd0Var);
                str = O0.title;
                lqb P0 = w1.P0(O0.id);
                int i4 = (P0 == null || (i4 = P0.participants_count) <= 0) ? O0.participants_count : i4;
                if (i4 > 0) {
                    M0 = rf6.H(',', "Members", i4);
                } else {
                    M0 = rf6.M0(2131743409, null);
                }
            } else {
                s8d b2 = w1.b2(Long.valueOf(j));
                if (b2 == null) {
                    str = "";
                } else {
                    nd0Var.p(b2);
                    wf0Var.g(b2, nd0Var);
                    str = iif.r(b2);
                }
                M0 = rf6.M0(2131743409, null);
            }
        }
        kna knaVar = new kna(activity);
        int i5 = ave.A6;
        boolean z4 = z2;
        boolean z5 = z3;
        knaVar.setBackground(ave.W(ave.q1(0.06f, ave.u0(i5, wueVar)), 24, 24));
        knaVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                gr1 gr1Var2 = gr1Var;
                switch (b) {
                    case 0:
                        wu1 wu1Var = gr1Var2.a;
                        wu1Var.r0.d();
                        if (wu1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", wu1Var.getUserConfig().e());
                            wu1Var.presentFragment(new jq6(bundle, null));
                            return;
                        }
                        boolean p02 = gd2.p0(wu1Var.e);
                        iqb iqbVar2 = wu1Var.e;
                        if (p02) {
                            wu1Var.presentFragment(ProfileActivity.m3(-iqbVar2.linked_monoforum_id));
                            return;
                        } else if (iqbVar2 != null) {
                            wu1Var.presentFragment(ProfileActivity.m3(-iqbVar2.id));
                            return;
                        } else {
                            s8d s8dVar2 = wu1Var.f;
                            if (s8dVar2 != null) {
                                wu1Var.presentFragment(ProfileActivity.m3(s8dVar2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        wu1 wu1Var2 = gr1Var2.a;
                        t7 t7Var = wu1Var2.n0;
                        if (t7Var != null && wu1Var2.r0 != null) {
                            t7Var.A();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.V();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = wu1Var2.n0.getPopupLayout();
                            wx5 L = wx5.L(wu1Var2, view);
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
                                            drawable2 = new a79(2131623944, pm.M(24.0f), pm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = wu1Var2.x1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (wu1Var2.getMessagesController().t2(wu1Var2.q6, wu1Var2.b(), null)) {
                                                L.b(c8Var.getIconResId(), text, new zn1(wu1Var2, (byte) 10), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new xi1(wu1Var2, L, (byte) 13), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, ave.z8, ave.y8, new nm1(wu1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof a79) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof d79) {
                                                        d79 d79Var = (d79) c8Var2.getImageView();
                                                        d79Var.setAnimation((a79) drawable3);
                                                        d79Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, ave.z8, ave.y8, new ro1(c8Var, (byte) 2));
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
        yi8Var.addView(knaVar, g2i.f(48.0f, -1, 51, pm.M(6.0f), i2 - pm.M(1.0f), pm.M(52.0f), 0));
        knaVar.addView(wf0Var, g2i.f(40.0f, 40, 51, pm.M(6.0f), pm.M(4.0f), 0, 0));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231253);
        int u02 = ave.u0(i5, wueVar);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(new PorterDuffColorFilter(u02, mode));
        imageView.setBackground(ave.d0(ave.q1(0.06f, ave.u0(i5, wueVar)), 1, -1));
        imageView.setContentDescription(rf6.M0(2131754834, null));
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                Drawable drawable;
                Drawable drawable2;
                byte b = r2;
                gr1 gr1Var2 = gr1Var;
                switch (b) {
                    case 0:
                        wu1 wu1Var = gr1Var2.a;
                        wu1Var.r0.d();
                        if (wu1Var.n8()) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("dialog_id", wu1Var.getUserConfig().e());
                            wu1Var.presentFragment(new jq6(bundle, null));
                            return;
                        }
                        boolean p02 = gd2.p0(wu1Var.e);
                        iqb iqbVar2 = wu1Var.e;
                        if (p02) {
                            wu1Var.presentFragment(ProfileActivity.m3(-iqbVar2.linked_monoforum_id));
                            return;
                        } else if (iqbVar2 != null) {
                            wu1Var.presentFragment(ProfileActivity.m3(-iqbVar2.id));
                            return;
                        } else {
                            s8d s8dVar2 = wu1Var.f;
                            if (s8dVar2 != null) {
                                wu1Var.presentFragment(ProfileActivity.m3(s8dVar2.id));
                                return;
                            }
                            return;
                        }
                    default:
                        wu1 wu1Var2 = gr1Var2.a;
                        t7 t7Var = wu1Var2.n0;
                        if (t7Var != null && wu1Var2.r0 != null) {
                            t7Var.A();
                            q7 q7Var = t7Var.U;
                            if (q7Var != null) {
                                q7Var.V();
                            }
                            ActionBarPopupWindow$ActionBarPopupWindowLayout popupLayout = wu1Var2.n0.getPopupLayout();
                            wx5 L = wx5.L(wu1Var2, view);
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
                                            drawable2 = new a79(2131623944, pm.M(24.0f), pm.M(24.0f));
                                        } else if (drawable != null && drawable.getConstantState() != null) {
                                            drawable2 = drawable.getConstantState().newDrawable().mutate();
                                        } else {
                                            drawable2 = null;
                                        }
                                        r7 r7Var = wu1Var2.x1;
                                        if (r7Var != null && c8Var == r7Var.j) {
                                            if (wu1Var2.getMessagesController().t2(wu1Var2.q6, wu1Var2.b(), null)) {
                                                L.b(c8Var.getIconResId(), text, new zn1(wu1Var2, (byte) 10), false);
                                            } else {
                                                L.b(c8Var.getIconResId(), text, new xi1(wu1Var2, L, (byte) 13), false);
                                            }
                                        } else if (c8Var.getTag() instanceof Integer) {
                                            int intValue = ((Integer) c8Var.getTag()).intValue();
                                            Drawable drawable3 = drawable2;
                                            L.a(c8Var.getIconResId(), drawable3, text, null, ave.z8, ave.y8, new nm1(wu1Var2, intValue, (byte) 8));
                                            if (drawable3 instanceof a79) {
                                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) L.H;
                                                View childAt2 = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount() - 1);
                                                if (childAt2 instanceof c8) {
                                                    c8 c8Var2 = (c8) childAt2;
                                                    if (c8Var2.getImageView() instanceof d79) {
                                                        d79 d79Var = (d79) c8Var2.getImageView();
                                                        d79Var.setAnimation((a79) drawable3);
                                                        d79Var.d();
                                                    }
                                                }
                                            }
                                        } else {
                                            L.a(c8Var.getIconResId(), drawable2, text, null, ave.z8, ave.y8, new ro1(c8Var, (byte) 2));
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
        yi8Var.addView(imageView, g2i.f(40.0f, 40, 53, 0, pm.M(3.0f) + i2, pm.M(8.0f), 0));
        this.n = imageView;
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(pm.o());
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setTextColor(ave.u0(i5, wueVar));
        textView.setText(str);
        textView.setIncludeFontPadding(false);
        knaVar.addView(textView, g2i.f(-2.0f, -1, 51, pm.M(58.0f), pm.M(7.0f), pm.M(6.0f), 0));
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 13.0f);
        textView2.setSingleLine();
        textView2.setEllipsize(truncateAt);
        int i6 = ave.s6;
        textView2.setTextColor(ave.u0(i6, wueVar));
        textView2.setText(M0);
        textView2.setIncludeFontPadding(false);
        knaVar.addView(textView2, g2i.f(-2.0f, -1, 51, pm.M(58.0f), pm.M(26.0f), pm.M(6.0f), 0));
        FrameLayout frameLayout = new FrameLayout(activity);
        int M = pm.M(4.0f);
        frameLayout.setPadding(M, M, M, M);
        frameLayout.setBackground(new v6f(this, M));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView2.setImageResource(2131232517);
        imageView2.setColorFilter(new PorterDuffColorFilter(ave.u0(i6, wueVar), mode));
        frameLayout.addView(imageView2, g2i.d(20, 20.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        EditText editText = new EditText(activity);
        this.w = editText;
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setTextSize(1, 15.0f);
        editText.setSingleLine();
        editText.setImeOptions(268435459);
        editText.setHint(rf6.M0(2131745365, null));
        editText.setHintTextColor(ave.u0(i6, wueVar));
        editText.setTextColor(ave.u0(i5, wueVar));
        editText.addTextChangedListener(new yhb(this, (byte) 4));
        frameLayout.addView(editText, g2i.d(-1, -1.0f, 119, 48.0f, 0.0f, 12.0f, 0.0f));
        yi8Var.addView(frameLayout, g2i.f(48.0f, -1, 51, pm.M(12.0f) - M, (pm.M(56.0f) + i2) - M, pm.M(8.0f) - M, 0));
        rb9 rb9Var = new rb9(activity, wueVar);
        this.r = rb9Var;
        rb9Var.setLayoutManager(new l86());
        rb9Var.setPadding(0, pm.M(4.0f), 0, pm.M(8.0f));
        rb9Var.setClipToPadding(false);
        rb9Var.setVerticalScrollBarEnabled(false);
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        t43 t43Var = t43.h;
        ad3Var.i = t43Var;
        ad3Var.n(350L);
        ad3Var.d = (short) 160;
        rb9Var.setItemAnimator(ad3Var);
        rb9Var.setSelectorRadius(pm.M(16.0f));
        rb9Var.setSelectorDrawableColor(ave.q1(0.06f, ave.u0(i5, wueVar)));
        rq0 rq0Var = new rq0(this);
        this.s = rq0Var;
        rb9Var.setAdapter(rq0Var);
        rb9Var.setOnItemClickListener(new k0(this, gr1Var, (byte) 22));
        rb9Var.setOnItemLongClickListener((hb9) new zs9(this, gr1Var, (byte) 21));
        rb9Var.l(new w6f(this, i, j));
        yi8Var.addView(rb9Var, g2i.f(-1.0f, -1, 119, pm.M(8.0f), pm.M(100.0f) + i2, pm.M(8.0f), 0));
        pve pveVar = new pve(activity, wueVar, (byte) 13);
        this.V = pveVar;
        pveVar.setLayoutManager(new l86(0, false));
        pveVar.setPadding(pm.M(9.0f), 0, pm.M(9.0f), 0);
        pveVar.setClipToPadding(false);
        pveVar.setHorizontalScrollBarEnabled(false);
        pveVar.setOverScrollMode(2);
        ad3 ad3Var2 = new ad3();
        ad3Var2.m = false;
        ad3Var2.C = false;
        ad3Var2.o(t43Var);
        ad3Var2.n(320L);
        pveVar.setItemAnimator(ad3Var2);
        xc xcVar = new xc(this, (byte) 23);
        this.W = xcVar;
        pveVar.setAdapter(xcVar);
        pveVar.setOnItemClickListener(new t39(this, (byte) 28));
        pveVar.setVisibility(8);
        yi8Var.addView(pveVar, g2i.f(36.0f, -1, 51, 0, pm.M(100.0f) + i2, 0, 0));
        int i7 = ave.X5;
        int u03 = ave.u0(i7, wueVar);
        View view = new View(activity);
        view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{u03, en2.p(u03, 0)}));
        yi8Var.addView(view, g2i.f(pm.M(16.0f), -1, 51, 0, pm.M(100.0f) + i2, 0, 0));
        View view2 = new View(activity);
        this.J = view2;
        view2.setBackground(new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{u03, en2.p(u03, 0)}));
        yi8Var.addView(view2, g2i.e(-1, 24, 87));
        this.I = view;
        o();
        if (j > 0) {
            s8dVar = gg7.w1(i).b2(Long.valueOf(j));
        } else {
            s8dVar = null;
        }
        if (!z4 && !z5 && ((O0 != null && gd2.w(15, O0)) || iif.x(s8dVar))) {
            FrameLayout frameLayout2 = new FrameLayout(activity);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(pm.M(25.0f));
            gradientDrawable.setColor(en2.p(u03, 224));
            frameLayout2.setBackground(gradientDrawable);
            frameLayout2.setElevation(pm.M(2.0f));
            frameLayout2.setPadding(pm.M(3.0f), pm.M(3.0f), pm.M(3.0f), pm.M(3.0f));
            TextView textView3 = new TextView(activity);
            textView3.setTextSize(1, 14.0f);
            textView3.setTypeface(pm.o());
            int i8 = ave.Bi;
            textView3.setTextColor(ave.u0(i8, wueVar));
            textView3.setText(rf6.M0(2131747852, null));
            textView3.setGravity(17);
            textView3.setPadding(pm.M(20.0f), 0, pm.M(22.0f), 0);
            textView3.setCompoundDrawablePadding(pm.M(8.0f));
            Drawable mutate = activity.getDrawable(2131231183).mutate();
            mutate.setColorFilter(new PorterDuffColorFilter(ave.u0(i8, wueVar), mode));
            textView3.setCompoundDrawablesWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setBackground(ave.Z(pm.M(22.0f), ave.u0(ave.xi, wueVar)));
            u8i.a(textView3);
            textView3.setOnClickListener(new kpe(this, gr1Var, (byte) 4));
            frameLayout2.addView(textView3, g2i.c(44.0f, -2));
            yi8Var.addView(frameLayout2, g2i.d(-2, 50.0f, 81, 0.0f, 0.0f, 0.0f, 8.0f));
            this.H = frameLayout2;
        }
        yi8Var.setBackgroundColor(ave.u0(i7, wueVar));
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
        ofFloat.addUpdateListener(new p6f(this, (byte) 1));
        this.e0.addListener(new u6f(this, (byte) 0));
        this.e0.setDuration(320L);
        this.e0.setInterpolator(t43.h);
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
        ofFloat.addUpdateListener(new p6f(this, (byte) 2));
        this.N.addListener(new u6f(this, (byte) 2));
        float abs = Math.abs(f - this.y) * getPanelWidth();
        if (Math.abs(f2) > pm.M(300.0f)) {
            j = Math.max(150.0f, Math.min(320.0f, (abs / Math.abs(f2)) * 1000.0f * 2.0f));
        } else {
            j = 320;
        }
        this.N.setDuration(j);
        this.N.setInterpolator(t43.h);
        this.N.start();
    }

    public final void b(float f) {
        pve pveVar = this.V;
        int childCount = pveVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = pveVar.getChildAt(i);
            float V1 = pm.V1(0.6f, 1.0f, f);
            childAt.setScaleX(V1);
            childAt.setScaleY(V1);
            childAt.setAlpha(f);
        }
    }

    public final void c() {
        s6f s6fVar = this.S;
        if (s6fVar != null) {
            pm.r(s6fVar);
            this.S = null;
        }
        if (this.R != 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.R, true);
            this.R = 0;
        }
    }

    public final void d() {
        a(0.0f, 0.0f);
        pm.x1(this.w);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.z5) {
            if (((Long) objArr[0]).longValue() == (-this.b)) {
                n();
            }
        } else if (i == 2) {
            n();
        } else if (i == ws7.m3) {
            if (this.d) {
                n();
            }
        } else if (i == ws7.r4) {
            pm.e0(this.r, new un0((byte) 12));
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int q1 = ave.q1(this.y, 687865856);
        Paint paint = this.x;
        paint.setColor(q1);
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        gr1 gr1Var = this.f;
        if (gr1Var != null && this.y > 0.0f) {
            gr1Var.a.I6(canvas);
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

    public final TLObject e(x6f x6fVar) {
        long n;
        gg7 w1 = gg7.w1(this.a);
        ox9 ox9Var = x6fVar.b;
        if (ox9Var != null) {
            n = ox9Var.a;
        } else {
            fyb fybVar = x6fVar.a;
            if (fybVar != null && this.c) {
                n = nth.n(fybVar.from_id);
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
        gg7 w1 = gg7.w1(i);
        if (j == zhf.h(i).e()) {
            return rf6.M0(2131747904, null);
        }
        if (j == 2666000) {
            return rf6.M0(2131754205, null);
        }
        if (j >= 0) {
            return iif.r(w1.b2(Long.valueOf(j)));
        }
        iqb O0 = w1.O0(Long.valueOf(-j));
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
            r5f r5fVar = gg7.w1(this.a).m4;
            long j2 = -this.b;
            q5f q5fVar = this.T;
            r6f r6fVar = new r6f(this, str, j, bool);
            r5fVar.getClass();
            ?? tLMethod = new TLMethod();
            tLMethod.peer = r5fVar.getMessagesController().n1(-j2);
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
            if (q5fVar != null) {
                tLMethod.offset_date = q5fVar.a;
                tLMethod.offset_id = q5fVar.b;
                tLMethod.offset_topic = q5fVar.c;
            }
            tLMethod.limit = 50;
            this.R = r5fVar.getConnectionsManager().sendRequest(tLMethod, new ec7(r5fVar, j2, r6fVar, (byte) 19));
        }
    }

    public final boolean k(x6f x6fVar) {
        if (h()) {
            fyb fybVar = x6fVar.a;
            if (fybVar != null) {
                long j = this.b0;
                if (j == 0 || fybVar.icon_emoji_id == j) {
                    Boolean bool = this.c0;
                    if (bool != null && fybVar.closed != bool.booleanValue()) {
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
        s6f s6fVar = new s6f(this, (byte) 0);
        this.S = s6fVar;
        if (z) {
            j = 350;
        } else {
            j = 0;
        }
        pm.i3(s6fVar, j);
    }

    public final boolean m(x6f x6fVar) {
        String str;
        ox9 ox9Var = x6fVar.b;
        String str2 = "";
        if (ox9Var != null) {
            String f = f(ox9Var.a);
            if (f != null) {
                str2 = f.toString();
            }
        } else {
            TLObject e = e(x6fVar);
            if (e instanceof s8d) {
                str2 = iif.r((s8d) e);
            } else if (e instanceof iqb) {
                str2 = ((iqb) e).title;
            } else {
                fyb fybVar = x6fVar.a;
                if (fybVar != null && (str = fybVar.title) != null) {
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
        rq0 rq0Var = this.s;
        if (visibility != 0 && this.y <= 0.0f && ((ArrayList) rq0Var.d).size() > 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) rq0Var.d;
        b7f b7fVar = (b7f) rq0Var.f;
        long j = b7fVar.b;
        int i = b7fVar.a;
        String str4 = b7fVar.P;
        boolean z5 = b7fVar.d;
        if (TextUtils.equals((String) rq0Var.e, str4) && b7fVar.y > 0.0f && !arrayList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        rq0Var.e = b7fVar.P;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        arrayList2.clear();
        if (z5) {
            f = 0.0f;
            z2 = z;
            m = null;
        } else {
            f = 0.0f;
            z2 = z;
            m = gg7.w1(i).m4.m(-j);
        }
        if (!z5) {
            xc xcVar = b7fVar.W;
            ArrayList arrayList4 = b7fVar.a0;
            if (b7fVar.g()) {
                f2 = f;
                arrayList = (ArrayList) gg7.w1(i).m4.f.f(-j);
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
            if (b7fVar.g()) {
                boolean[] zArr = {false, true};
                for (int i3 = 0; i3 < 2; i3++) {
                    boolean z6 = zArr[i3];
                    ?? obj3 = new Object();
                    obj3.b = Boolean.valueOf(z6);
                    arrayList5.add(obj3);
                }
            }
            if (arrayList5.isEmpty() && b7fVar.h()) {
                b7fVar.b0 = 0L;
                str = null;
                b7fVar.c0 = null;
                b7fVar.l(false);
            } else {
                str = null;
            }
            ArrayList arrayList7 = new ArrayList(arrayList4);
            arrayList4.clear();
            arrayList4.addAll(arrayList5);
            if (!arrayList7.isEmpty() && !arrayList5.isEmpty() && b7fVar.d0 > f2) {
                ma maVar = new ma(arrayList7, arrayList5);
                z4 = true;
                f48.a(maVar, true).c(xcVar);
            } else {
                z4 = true;
                xcVar.f();
            }
            b7fVar.setTagsShown(arrayList4.isEmpty() ^ z4);
        } else {
            z3 = z5;
            str = null;
        }
        if (TextUtils.isEmpty(b7fVar.P) && !b7fVar.h()) {
            arrayList2.add(new x6f(b7fVar));
        }
        if (z3) {
            ArrayList arrayList8 = gg7.w1(i).J1().j;
            int size2 = arrayList8.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj4 = arrayList8.get(i4);
                i4++;
                x6f x6fVar = new x6f(b7fVar);
                x6fVar.b = (ox9) obj4;
                if (!TextUtils.isEmpty(b7fVar.P) && !b7fVar.m(x6fVar)) {
                    TLObject e = b7fVar.e(x6fVar);
                    if (e instanceof s8d) {
                        str3 = iif.p((s8d) e);
                    } else if (e instanceof iqb) {
                        str3 = gd2.K(false, (iqb) e);
                    } else {
                        str3 = str;
                    }
                    if (str3 != null && str3.toLowerCase().contains(b7fVar.P)) {
                    }
                }
                arrayList2.add(x6fVar);
            }
            rq0Var.E(arrayList3, z2);
        } else {
            boolean z7 = z2;
            HashSet hashSet = new HashSet();
            if (m != null) {
                int size3 = m.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = m.get(i5);
                    i5++;
                    x6f x6fVar2 = new x6f(b7fVar);
                    x6fVar2.a = (fyb) obj5;
                    if (!TextUtils.isEmpty(b7fVar.P) && !b7fVar.m(x6fVar2)) {
                        TLObject e2 = b7fVar.e(x6fVar2);
                        if (e2 instanceof s8d) {
                            str2 = iif.p((s8d) e2);
                        } else if (e2 instanceof iqb) {
                            str2 = gd2.K(false, (iqb) e2);
                        } else {
                            str2 = str;
                        }
                        if (str2 != null && str2.toLowerCase().contains(b7fVar.P)) {
                        }
                    }
                    if (b7fVar.k(x6fVar2)) {
                        arrayList2.add(x6fVar2);
                        hashSet.add(Long.valueOf(x6fVar2.a()));
                    }
                }
            }
            if (b7fVar.i()) {
                ArrayList arrayList9 = b7fVar.Q;
                int size4 = arrayList9.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj6 = arrayList9.get(i6);
                    i6++;
                    x6f x6fVar3 = new x6f(b7fVar);
                    x6fVar3.a = (fyb) obj6;
                    if (b7fVar.k(x6fVar3) && hashSet.add(Long.valueOf(x6fVar3.a()))) {
                        arrayList2.add(x6fVar3);
                    }
                }
            }
            rq0Var.E(arrayList3, z7);
        }
        this.r.post(new s6f(this, (byte) 1));
    }

    public final void o() {
        View view;
        View view2 = this.I;
        if (view2 != null && (view = this.J) != null) {
            rb9 rb9Var = this.r;
            view2.setAlpha(Utilities.i(rb9Var.computeVerticalScrollOffset() / pm.M(16.0f), 1.0f, 0.0f));
            if (this.H != null) {
                view.setAlpha(1.0f);
            } else {
                view.setAlpha(Utilities.i(((rb9Var.computeVerticalScrollRange() - rb9Var.computeVerticalScrollOffset()) - rb9Var.computeVerticalScrollExtent()) / pm.M(16.0f), 1.0f, 0.0f));
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        ws7.f(i).a(this, ws7.z5);
        ws7.f(i).a(this, 2);
        ws7.f(i).a(this, ws7.m3);
        ws7.e().a(this, ws7.r4);
        if (g()) {
            r5f r5fVar = gg7.w1(i).m4;
            long j = -this.b;
            LongSparseIntArray longSparseIntArray = r5fVar.n;
            long j2 = -j;
            if (!r5fVar.getMessagesController().F2(j2) && longSparseIntArray.get(j, 0) == 0 && System.currentTimeMillis() - r5fVar.h.get(j, 0L) >= 300000) {
                longSparseIntArray.put(j, 1);
                ?? tLMethod = new TLMethod();
                tLMethod.peer = r5fVar.getMessagesController().n1(j2);
                tLMethod.limit = 1;
                r5fVar.getConnectionsManager().sendRequest(tLMethod, new hv2(r5fVar, j, (byte) 9));
            }
        }
        n();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        ws7.f(i).n(this, ws7.z5);
        ws7.f(i).n(this, 2);
        ws7.f(i).n(this, ws7.m3);
        ws7.e().n(this, ws7.r4);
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
        WeakHashMap weakHashMap = fqf.a;
        qbg a = ypf.a(this);
        if (a != null) {
            i5 = a.a.f(2).d;
        } else {
            i5 = 0;
        }
        if (i5 != this.K) {
            this.K = i5;
            rb9 rb9Var = this.r;
            View view = this.J;
            FrameLayout frameLayout = this.H;
            if (frameLayout != null) {
                ((FrameLayout.LayoutParams) frameLayout.getLayoutParams()).bottomMargin = pm.M(8.0f) + i5;
                view.getLayoutParams().height = pm.M(64.0f) + i5;
                rb9Var.setPadding(0, pm.M(4.0f), 0, pm.M(66.0f) + i5);
            } else {
                view.getLayoutParams().height = pm.M(24.0f) + i5;
                rb9Var.setPadding(0, pm.M(4.0f), 0, pm.M(8.0f) + i5);
            }
            this.h.requestLayout();
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        wu1 wu1Var;
        t7 y7;
        a aVar;
        WeakHashMap weakHashMap = fqf.a;
        qbg a = ypf.a(this);
        int i4 = 0;
        if (a != null) {
            i3 = pm.J0(a, false).c;
        } else {
            i3 = 0;
        }
        int i5 = this.L;
        yi8 yi8Var = this.h;
        if (i3 != i5) {
            this.L = i3;
            yi8Var.getLayoutParams().width = getPanelWidth();
            yi8Var.setPadding(0, 0, i3, 0);
            yi8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
        }
        int size = View.MeasureSpec.getSize(i);
        gr1 gr1Var = this.f;
        if (gr1Var != null && (y7 = (wu1Var = gr1Var.a).y7()) != null) {
            aVar = ((e) wu1Var).actionBar;
            i4 = (int) ((aVar.getWidth() - ((y7.getWidth() / 2.0f) + (y7.getX() + ((View) y7.getParent()).getX()))) + pm.M(31.0f));
        }
        int max = Math.max(pm.M(200.0f), Math.min(pm.M(288.0f), (size - this.L) - i4));
        if (max != this.M) {
            this.M = max;
            yi8Var.getLayoutParams().width = getPanelWidth();
            yi8Var.setTranslationX((1.0f - this.y) * getPanelWidth());
            this.s.f();
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7f.onTouchEvent(android.view.MotionEvent):boolean");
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
                ofFloat.addUpdateListener(new p6f(this, (byte) 0));
                this.n0.addListener(new u6f(this, (byte) 1));
                this.n0.setDuration(320L);
                this.n0.setInterpolator(t43.h);
                this.n0.start();
            }
        }
        this.h.setTranslationX((1.0f - this.y) * getPanelWidth());
        if (this.y <= 0.0f && !this.f0) {
            i = 8;
        }
        setVisibility(i);
        invalidate();
        gr1 gr1Var = this.f;
        if (gr1Var != null) {
            gr1Var.a.q1.invalidate();
        }
    }

    public void settle(float f) {
        boolean z = false;
        float f2 = 0.0f;
        if (Math.abs(f) <= pm.M(300.0f) ? this.y > 0.5f : f < 0.0f) {
            z = true;
        }
        if (z) {
            n();
            f2 = 1.0f;
        }
        a(f2, f);
        if (!z) {
            pm.x1(this.w);
        }
    }
}
