package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
public abstract class hx4 extends FrameLayout implements ut7 {
    public static final ss6 m0 = new ss6();
    public final TextView E;
    public final Drawable F;
    public final c72 G;
    public final t7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final g61 K;
    public boolean L;
    public final boolean M;
    public final boolean N;
    public int O;
    public final float P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final zm T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public fkc a0;
    public final b83 b;
    public hkc b0;
    public final Paint c;
    public final ArrayList c0;
    public final xu d;
    public boolean d0;
    public final ds0 e;
    public boolean e0;
    public final bx4 f;
    public ss6 f0;
    public List g0;
    public final FrameLayout h;
    public final wp h0;
    public final ux4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final ce9 n;
    public final zw4 r;
    public final pab s;
    public final c26 w;
    public boolean x;
    public final a y;

    public hx4(int i, Context context, b83 b83Var, ss6 ss6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        tx4 tx4Var;
        ss6 ss6Var2 = ss6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new zm(this, 0L, 350L, n63.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new wp((byte) 4);
        this.i0 = new ux4(new WeakReference(this), new ql4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = b83Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(ul.M(2.33f), 0.0f, ul.M(-0.4f), 134217728);
        xu xuVar = new xu(this, context, b83Var, (byte) 22);
        this.d = xuVar;
        xuVar.setItemSelectorColorProvider(new ql4((byte) 21));
        bx4 bx4Var = new bx4(this);
        this.f = bx4Var;
        xuVar.setAdapter(bx4Var);
        ds0 ds0Var = new ds0(this, (byte) 3);
        this.e = ds0Var;
        xuVar.setLayoutManager(ds0Var);
        xuVar.setFastScrollEnabled(1);
        xuVar.setFastScrollVisible(true);
        xuVar.getFastScroll().setAlpha(0.0f);
        ds0Var.O = new gs1(this, (byte) 6);
        xuVar.i(new hs1((byte) 6));
        xuVar.setClipToPadding(false);
        addView(xuVar, n0f.e(-1, -1, 119));
        xuVar.setOnItemClickListener(new qd9(this) {
            public final hx4 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                fkc fkcVar;
                byte b = r2;
                Bitmap bitmap = null;
                hx4 hx4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = hx4Var.k0;
                        ArrayList arrayList3 = hx4Var.c0;
                        if (i2 >= 2 && hx4Var.a0 != null && (view instanceof dx4)) {
                            dx4 dx4Var = (dx4) view;
                            int i3 = i2 - 2;
                            if (hx4Var.d0) {
                                if (i3 == 0) {
                                    hx4Var.f(hx4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (hx4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    ufb ufbVar = (ufb) arrayList3.get(i3);
                                    fkc fkcVar2 = hx4Var.a0;
                                    if (ufbVar.K) {
                                        bitmap = hx4.e(dx4Var);
                                    }
                                    fkcVar2.a(ufbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < hx4Var.g0.size()) {
                                ct6 ct6Var = (ct6) hx4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !hx4Var.R) {
                                    fkc fkcVar3 = hx4Var.a0;
                                    if (ct6Var.b && !ct6Var.d()) {
                                        bitmap = hx4.e(dx4Var);
                                    }
                                    fkcVar3.a(ct6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(ct6Var)) {
                                    arrayList2.remove(ct6Var);
                                } else if (arrayList2.size() + 1 > hx4Var.S) {
                                    int i4 = -hx4Var.O;
                                    hx4Var.O = i4;
                                    ul.C3(i4, dx4Var, null);
                                    by0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(ct6Var);
                                }
                                ul.X3(hx4Var.d);
                                hx4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        zw4 zw4Var = hx4Var.r;
                        t7 t7Var = hx4Var.H;
                        if (t7Var != null) {
                            ul.v1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < zw4Var.c.size() && (fkcVar = hx4Var.a0) != null) {
                            fkcVar.a(zw4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        xuVar.setOnItemLongClickListener(new ow3(this, (byte) 25));
        xuVar.setOnScrollListener(new yw4(this, (byte) 0));
        a aVar = new a(context, b83Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231246);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, n0f.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new jp2(this, (byte) 18));
        s6 x = aVar.x();
        c72 c72Var = new c72(this, context, x, b83Var, (byte) 1);
        this.G = c72Var;
        c72Var.setSubMenuOpenSide(1);
        if (ul.Q1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(c72Var, 0, n0f.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        c72Var.setOnClickListener(new View.OnClickListener(this) {
            public final hx4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hx4 hx4Var = this.b;
                switch (b) {
                    case 0:
                        if (hx4Var.J.getAlpha() >= 0.25f) {
                            hx4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        hx4Var.g(false);
                        return;
                    case 2:
                        hx4Var.G.U(null, null);
                        return;
                    default:
                        if (hx4Var.J.getAlpha() >= 0.25f) {
                            hx4Var.g(false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        textView.setTypeface(ul.o());
        Drawable mutate = context.getResources().getDrawable(2131231259).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(ul.M(4.0f));
        textView.setPadding(0, ul.m, ul.M(10.0f), 0);
        c72Var.addView(textView, n0f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, n0f.e(-1, -1, 119));
        ce9 ce9Var = new ce9(context, b83Var);
        this.n = ce9Var;
        ce9Var.setLayoutManager(new ba5(3));
        zw4 zw4Var = new zw4(this);
        this.r = zw4Var;
        ce9Var.setAdapter(zw4Var);
        ce9Var.setOnScrollListener(new yw4(this, (byte) 1));
        ce9Var.setClipToPadding(true);
        float f3 = 10.0f;
        ce9Var.i(new hs1((byte) 5));
        frameLayout.addView(ce9Var, n0f.e(-1, -1, 119));
        mn2 mn2Var = new mn2(context, b83Var, (byte) 1);
        mn2Var.setViewType(2);
        mn2Var.setAlpha(0.0f);
        mn2Var.setVisibility(8);
        frameLayout.addView(mn2Var, n0f.e(-1, -1, 119));
        pab pabVar = new pab(context, mn2Var, 11, b83Var);
        this.s = pabVar;
        pabVar.d.setTextSize(1, 16.0f);
        qwb.X(pabVar.d, svb.y6, b83Var);
        pabVar.d.setTypeface(null);
        pabVar.d.setText(fg6.M0(2131745433, null));
        this.w = new c26(this, false, new cm3(this, (byte) 10));
        frameLayout.addView(pabVar, n0f.e(-1, -1, 119));
        ce9Var.setEmptyView(pabVar);
        t7 a = x.a(0, 2131232510);
        a.N();
        a.I = new fn0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(fg6.M0(2131745434, null));
        ce9Var.setOnItemClickListener(new qd9(this) {
            public final hx4 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                fkc fkcVar;
                byte b = r2;
                Bitmap bitmap = null;
                hx4 hx4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = hx4Var.k0;
                        ArrayList arrayList3 = hx4Var.c0;
                        if (i2 >= 2 && hx4Var.a0 != null && (view instanceof dx4)) {
                            dx4 dx4Var = (dx4) view;
                            int i3 = i2 - 2;
                            if (hx4Var.d0) {
                                if (i3 == 0) {
                                    hx4Var.f(hx4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (hx4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    ufb ufbVar = (ufb) arrayList3.get(i3);
                                    fkc fkcVar2 = hx4Var.a0;
                                    if (ufbVar.K) {
                                        bitmap = hx4.e(dx4Var);
                                    }
                                    fkcVar2.a(ufbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < hx4Var.g0.size()) {
                                ct6 ct6Var = (ct6) hx4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !hx4Var.R) {
                                    fkc fkcVar3 = hx4Var.a0;
                                    if (ct6Var.b && !ct6Var.d()) {
                                        bitmap = hx4.e(dx4Var);
                                    }
                                    fkcVar3.a(ct6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(ct6Var)) {
                                    arrayList2.remove(ct6Var);
                                } else if (arrayList2.size() + 1 > hx4Var.S) {
                                    int i4 = -hx4Var.O;
                                    hx4Var.O = i4;
                                    ul.C3(i4, dx4Var, null);
                                    by0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(ct6Var);
                                }
                                ul.X3(hx4Var.d);
                                hx4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        zw4 zw4Var2 = hx4Var.r;
                        t7 t7Var = hx4Var.H;
                        if (t7Var != null) {
                            ul.v1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < zw4Var2.c.size() && (fkcVar = hx4Var.a0) != null) {
                            fkcVar.a(zw4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = qh7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                ufb ufbVar = (ufb) obj;
                if (!ufbVar.g && !ufbVar.w) {
                    this.c0.add(ufbVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            qwb.h(svb.h5, b83Var, linearLayout);
            linearLayout.setPadding(ul.M(10.0f), ul.M(10.0f), ul.M(10.0f), ul.M(ul.n > 0 ? 0.0f : f3) + ul.n);
            addView(linearLayout, n0f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(ul.M(32.0f));
            linearLayout.setVisibility(8);
            g61 g61Var = new g61(b83Var, context, true);
            g61Var.setRoundRadius(24);
            this.K = g61Var;
            g61Var.i(fg6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(g61Var, n0f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                g61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final hx4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        hx4 hx4Var = this.b;
                        switch (b) {
                            case 0:
                                if (hx4Var.J.getAlpha() >= 0.25f) {
                                    hx4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                hx4Var.g(false);
                                return;
                            case 2:
                                hx4Var.G.U(null, null);
                                return;
                            default:
                                if (hx4Var.J.getAlpha() >= 0.25f) {
                                    hx4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            g61 g61Var2 = new g61(b83Var, context, z3);
            g61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            ro2 ro2Var = new ro2(2131231948, 0);
            ro2Var.r = -ul.M(1.33f);
            ro2Var.s = ul.M(0.66f);
            spannableStringBuilder.setSpan(ro2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fg6.M0(2131744378, null));
            g61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(g61Var2, n0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            g61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final hx4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    hx4 hx4Var = this.b;
                    switch (b) {
                        case 0:
                            if (hx4Var.J.getAlpha() >= 0.25f) {
                                hx4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            hx4Var.g(false);
                            return;
                        case 2:
                            hx4Var.G.U(null, null);
                            return;
                        default:
                            if (hx4Var.J.getAlpha() >= 0.25f) {
                                hx4Var.g(false);
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            this.J = null;
            this.K = null;
            ImageView imageView = new ImageView(context);
            this.I = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231201);
            int M = ul.M(56.0f);
            int i3 = svb.Di;
            ShapeDrawable K = svb.K(M, svb.w0(i3, b83Var));
            mwb M2 = qwb.M(i3);
            imageView.setBackground(K);
            qwb.j(imageView, K, M2, null, b83Var);
            b7f.b(imageView, 0.1f, 1.5f);
            addView(imageView, n0f.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final hx4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    hx4 hx4Var = this.b;
                    switch (b) {
                        case 0:
                            if (hx4Var.J.getAlpha() >= 0.25f) {
                                hx4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            hx4Var.g(false);
                            return;
                        case 2:
                            hx4Var.G.U(null, null);
                            return;
                        default:
                            if (hx4Var.J.getAlpha() >= 0.25f) {
                                hx4Var.g(false);
                                return;
                            }
                            return;
                    }
                }
            });
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.7f);
            imageView.setScaleY(0.7f);
        }
        wp wpVar = this.h0;
        if (xx4.n != null) {
            tx4Var = xx4.n.d;
        } else {
            tx4Var = null;
        }
        wpVar.q(tx4Var, new ql4((byte) 20));
        if (ss6Var2 != null && ss6Var2 != m0) {
            ss6Var2 = this.h0.f(ss6Var2);
        }
        i();
        if (ss6Var2 != null && (ss6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = ss6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ss6Var2 = (ss6) this.j0.get(0);
                this.f0 = ss6Var2;
            } else {
                ss6Var2 = (ss6) this.h0.f;
                this.f0 = ss6Var2;
            }
        }
        this.g0 = b(ss6Var2);
        j();
        ss6 ss6Var3 = this.f0;
        if (ss6Var3 == ((ss6) this.h0.f)) {
            this.E.setText(fg6.M0(2131752196, null));
            return;
        }
        ss6 ss6Var4 = m0;
        TextView textView2 = this.E;
        if (ss6Var3 == ss6Var4) {
            textView2.setText(fg6.M0(2131744275, null));
        } else {
            textView2.setText(ss6Var3.c);
        }
    }

    public static void d(hx4 hx4Var, tx4 tx4Var) {
        wp wpVar = hx4Var.h0;
        ArrayList arrayList = hx4Var.k0;
        if (wpVar.q(tx4Var, new ql4((byte) 18))) {
            hx4Var.i();
            ss6 ss6Var = hx4Var.f0;
            if (ss6Var == null) {
                ArrayList arrayList2 = hx4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ss6Var = (ss6) hx4Var.j0.get(0);
                    hx4Var.f0 = ss6Var;
                } else {
                    ss6Var = (ss6) wpVar.f;
                    hx4Var.f0 = ss6Var;
                }
            } else if (ss6Var != m0) {
                ss6Var = wpVar.f(ss6Var);
                if (ss6Var == null) {
                    ss6Var = (ss6) wpVar.f;
                }
                hx4Var.f0 = ss6Var;
            }
            hx4Var.g0 = hx4Var.b(ss6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof ct6) && ((mx4) wpVar.a).b((ct6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            hx4Var.j();
            bx4 bx4Var = hx4Var.f;
            if (bx4Var != null) {
                bx4Var.f();
            }
        }
    }

    public static Bitmap e(dx4 dx4Var) {
        Bitmap bitmap;
        if (dx4Var != null && (bitmap = dx4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(ss6 ss6Var) {
        if (ss6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = ss6Var.e;
        pw4 pw4Var = ss6Var.f;
        boolean z = this.M;
        int i = 0;
        if (pw4Var != null) {
            if (!z) {
                return abstractList;
            }
            sw4[] sw4VarArr = pw4Var.e;
            sw4[] sw4VarArr2 = new sw4[sw4VarArr.length];
            int length = sw4VarArr.length;
            int i2 = 0;
            while (i < length) {
                sw4 sw4Var = sw4VarArr[i];
                if (!sw4Var.c) {
                    sw4VarArr2[i2] = sw4Var;
                    i2++;
                }
                i++;
            }
            mx4 mx4Var = (mx4) this.h0.a;
            if (i2 != sw4VarArr.length) {
                sw4VarArr = (sw4[]) Arrays.copyOf(sw4VarArr2, i2);
            }
            return new jx4(sw4VarArr, mx4Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            ct6 ct6Var = (ct6) abstractList.get(i);
            if (!z || !ct6Var.b) {
                arrayList.add(ct6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.D5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = qh7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    ufb ufbVar = (ufb) obj;
                    if (!ufbVar.g && !ufbVar.w) {
                        arrayList.add(ufbVar);
                    }
                }
            }
            i();
            j();
            bx4 bx4Var = this.f;
            if (bx4Var != null) {
                bx4Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= f10.d(32.0f, a.getCurrentActionBarHeight() + ul.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float d = this.T.d(z);
        float T1 = ul.T1(h, 0.0f, d);
        if (z != this.x) {
            this.x = z;
            c(z);
            ViewPropertyAnimator animate = this.d.getFastScroll().animate();
            if (this.x) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).start();
        }
        a aVar = this.y;
        if (aVar != null) {
            aVar.setAlpha(d);
            if (d <= 0.0f) {
                i = 8;
            }
            if (aVar.getVisibility() != i) {
                aVar.setVisibility(i);
            }
        }
        b6 b6Var = this.l0;
        if (b6Var != null) {
            b6Var.setAlpha(1.0f - d);
        }
        RectF rectF = ul.P;
        rectF.set(0.0f, T1, getWidth(), ul.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, ul.M(14.0f), ul.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, T1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(ss6 ss6Var, boolean z) {
        this.f0 = ss6Var;
        this.g0 = b(ss6Var);
        this.k0.clear();
        j();
        ss6 ss6Var2 = this.f0;
        ss6 ss6Var3 = (ss6) this.h0.f;
        TextView textView = this.E;
        if (ss6Var2 == ss6Var3) {
            textView.setText(fg6.M0(2131752196, null));
        } else if (ss6Var2 == m0) {
            textView.setText(fg6.M0(2131744275, null));
        } else {
            textView.setText(ss6Var2.c);
        }
        this.f.f();
        ds0 ds0Var = this.e;
        if (z) {
            n96 n96Var = new n96(getContext(), 2);
            n96Var.a = 1;
            n96Var.p = ul.M(16.0f) + (-a.getCurrentActionBarHeight());
            ds0Var.v0(n96Var);
            return;
        }
        ds0Var.g1(1, ul.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        dx4 dx4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((ct6) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    xu xuVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ct6 ct6Var = (ct6) obj;
                        if (ct6Var.b && !ct6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < xuVar.getChildCount()) {
                                    View childAt = xuVar.getChildAt(i2);
                                    if (childAt instanceof dx4) {
                                        dx4Var = (dx4) childAt;
                                        if (dx4Var.T == ct6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    dx4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(dx4Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        ul.X3(xuVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (ul.q.y * 0.35f);
    }

    public ss6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752079;
        }
        return fg6.M0(i, null);
    }

    public final int h() {
        int padding;
        xu xuVar = this.d;
        if (xuVar != null && xuVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < xuVar.getChildCount(); i2++) {
                View childAt = xuVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (xuVar == null) {
            return padding;
        }
        return ul.W1(xuVar.getAlpha(), 0, padding);
    }

    public final void i() {
        vc vcVar;
        c72 c72Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c72Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new uw4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        ss6 ss6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), ss6Var);
        }
        boolean isEmpty2 = this.j0.isEmpty();
        TextView textView = this.E;
        if (isEmpty2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.F, (Drawable) null);
        int size = this.j0.size();
        for (int i = 0; i < size; i++) {
            ss6 ss6Var2 = (ss6) this.j0.get(i);
            b83 b83Var = this.b;
            if (ss6Var2 == ss6Var) {
                vcVar = new vc(getContext(), ss6Var2.d, fg6.N0("StoryDraftsAlbum"), arrayList3.size(), b83Var);
            } else {
                List b = b(ss6Var2);
                if (!b.isEmpty()) {
                    vcVar = new vc(getContext(), ss6Var2.d, ss6Var2.c, b.size(), b83Var);
                }
            }
            c72Var.getPopupLayout().addView(vcVar);
            vcVar.setOnClickListener(new og3(this, ss6Var2, (byte) 19));
        }
    }

    public final void j() {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2 = this.j0;
        boolean z2 = true;
        if (arrayList2 != null && !arrayList2.isEmpty() && this.j0.get(0) == this.f0 && this.c0.size() > 2) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z || (this.f0 != m0 && ((arrayList = this.j0) == null || arrayList.isEmpty() || this.j0.get(0) != this.f0))) {
            z2 = false;
        }
        this.e0 = z2;
    }

    public final void k() {
        float f;
        float f2;
        int M;
        ArrayList arrayList = this.k0;
        boolean isEmpty = arrayList.isEmpty();
        boolean z = !isEmpty;
        float f3 = 0.0f;
        float f4 = 1.0f;
        ImageView imageView = this.I;
        if (imageView != null) {
            ViewPropertyAnimator animate = imageView.animate();
            if (!isEmpty) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            float f5 = 0.7f;
            if (!isEmpty) {
                f2 = 1.0f;
            } else {
                f2 = 0.7f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!isEmpty) {
                f5 = 1.0f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f5);
            if (!isEmpty) {
                M = -ul.n;
            } else {
                M = ul.M(8.0f);
            }
            er8.t(scaleY.translationY(M), n63.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            g61 g61Var = this.K;
            if (g61Var != null) {
                g61Var.i(fg6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int M2 = ul.M(10.0f);
            int M3 = ul.M(10.0f);
            int M4 = ul.M(10.0f);
            if (ul.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(M2, M3, M4, ul.M(f6) + ul.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = ul.M(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(n63.h).setDuration(320L).setListener(new oi4((byte) 3, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        xx4 a = xx4.a();
        ArrayList arrayList = a.c;
        ux4 ux4Var = this.i0;
        if (!arrayList.contains(ux4Var)) {
            arrayList.add(ux4Var);
        }
        tx4 tx4Var = a.d;
        if (tx4Var != null) {
            d(this, tx4Var);
        }
        yt7.f(this.a).b(this, yt7.D5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xx4.a().c(this.i0);
        yt7.f(this.a).n(this, yt7.D5);
        dx4.f0.clear();
        dx4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = dx4.d0;
            if (i < arrayList.size()) {
                ((br3) arrayList.get(i)).cleanupQueue();
                ((br3) arrayList.get(i)).recycle();
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + ul.m;
        xu xuVar = this.d;
        xuVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = ul.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + ul.m;
        int M3 = ul.M(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            M = 0;
        } else {
            if (ul.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            M = ul.M(i3 + 114);
        }
        xuVar.setPadding(M2, currentActionBarHeight2, M3, M + ul.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-ul.n);
        }
        if (linearLayout != null) {
            int M4 = ul.M(10.0f);
            int M5 = ul.M(10.0f);
            int M6 = ul.M(10.0f);
            if (ul.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(M4, M5, M6, ul.M(f2) + ul.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + ul.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = ul.n;
        int i4 = ul.m;
        int M7 = ul.M(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i4, M7, 0);
        if (!ul.Q1()) {
            Point point = ul.q;
            if (point.x > point.y) {
                f = 18.0f;
                textView.setTextSize(f);
                super.onMeasure(i, i2);
            }
        }
        f = 20.0f;
        textView.setTextSize(f);
        super.onMeasure(i, i2);
    }

    public void setMaxCount(int i) {
        this.S = i;
    }

    public void setMultipleOnClick(boolean z) {
        if (this.R != z) {
            this.R = z;
            ul.X3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(fkc fkcVar) {
        this.a0 = fkcVar;
    }

    public void setOnSelectMultipleListener(hkc hkcVar) {
        this.b0 = hkcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
