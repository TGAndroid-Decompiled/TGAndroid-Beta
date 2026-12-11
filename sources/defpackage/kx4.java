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
public abstract class kx4 extends FrameLayout implements nu7 {
    public static final lt6 m0 = new lt6();
    public final TextView E;
    public final Drawable F;
    public final d72 G;
    public final t7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final l61 K;
    public boolean L;
    public final boolean M;
    public final boolean N;
    public int O;
    public final float P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final fn T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public qkc a0;
    public final e83 b;
    public skc b0;
    public final Paint c;
    public final ArrayList c0;
    public final bv d;
    public boolean d0;
    public final js0 e;
    public boolean e0;
    public final ex4 f;
    public lt6 f0;
    public List g0;
    public final FrameLayout h;
    public final dq h0;
    public final wx4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final ye9 n;
    public final cx4 r;
    public final gbb s;
    public final f36 w;
    public boolean x;
    public final a y;

    public kx4(int i, Context context, e83 e83Var, lt6 lt6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        vx4 vx4Var;
        lt6 lt6Var2 = lt6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new fn(this, 0L, 350L, r63.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new dq((byte) 4);
        this.i0 = new wx4(new WeakReference(this), new ul4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = e83Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(am.M(2.33f), 0.0f, am.M(-0.4f), 134217728);
        bv bvVar = new bv(this, context, e83Var, (byte) 22);
        this.d = bvVar;
        bvVar.setItemSelectorColorProvider(new ul4((byte) 21));
        ex4 ex4Var = new ex4(this);
        this.f = ex4Var;
        bvVar.setAdapter(ex4Var);
        js0 js0Var = new js0(this, (byte) 3);
        this.e = js0Var;
        bvVar.setLayoutManager(js0Var);
        bvVar.setFastScrollEnabled(1);
        bvVar.setFastScrollVisible(true);
        bvVar.getFastScroll().setAlpha(0.0f);
        js0Var.O = new js1(this, (byte) 6);
        bvVar.i(new ks1((byte) 6));
        bvVar.setClipToPadding(false);
        addView(bvVar, b1f.e(-1, -1, 119));
        bvVar.setOnItemClickListener(new me9(this) {
            public final kx4 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                qkc qkcVar;
                byte b = r2;
                Bitmap bitmap = null;
                kx4 kx4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = kx4Var.k0;
                        ArrayList arrayList3 = kx4Var.c0;
                        if (i2 >= 2 && kx4Var.a0 != null && (view instanceof gx4)) {
                            gx4 gx4Var = (gx4) view;
                            int i3 = i2 - 2;
                            if (kx4Var.d0) {
                                if (i3 == 0) {
                                    kx4Var.f(kx4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (kx4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    kgb kgbVar = (kgb) arrayList3.get(i3);
                                    qkc qkcVar2 = kx4Var.a0;
                                    if (kgbVar.K) {
                                        bitmap = kx4.e(gx4Var);
                                    }
                                    qkcVar2.a(kgbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < kx4Var.g0.size()) {
                                vt6 vt6Var = (vt6) kx4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !kx4Var.R) {
                                    qkc qkcVar3 = kx4Var.a0;
                                    if (vt6Var.b && !vt6Var.d()) {
                                        bitmap = kx4.e(gx4Var);
                                    }
                                    qkcVar3.a(vt6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(vt6Var)) {
                                    arrayList2.remove(vt6Var);
                                } else if (arrayList2.size() + 1 > kx4Var.S) {
                                    int i4 = -kx4Var.O;
                                    kx4Var.O = i4;
                                    am.D3(i4, gx4Var, null);
                                    gy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(vt6Var);
                                }
                                am.Y3(kx4Var.d);
                                kx4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        cx4 cx4Var = kx4Var.r;
                        t7 t7Var = kx4Var.H;
                        if (t7Var != null) {
                            am.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < cx4Var.c.size() && (qkcVar = kx4Var.a0) != null) {
                            qkcVar.a(cx4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        bvVar.setOnItemLongClickListener(new lw3(this, (byte) 26));
        bvVar.setOnScrollListener(new bx4(this, (byte) 0));
        a aVar = new a(context, e83Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231246);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, b1f.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new ii2(this, (byte) 19));
        s6 x = aVar.x();
        d72 d72Var = new d72(this, context, x, e83Var, (byte) 1);
        this.G = d72Var;
        d72Var.setSubMenuOpenSide(1);
        if (am.R1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(d72Var, 0, b1f.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        d72Var.setOnClickListener(new View.OnClickListener(this) {
            public final kx4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                kx4 kx4Var = this.b;
                switch (b) {
                    case 0:
                        if (kx4Var.J.getAlpha() >= 0.25f) {
                            kx4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        kx4Var.g(false);
                        return;
                    case 2:
                        kx4Var.G.U(null, null);
                        return;
                    default:
                        if (kx4Var.J.getAlpha() >= 0.25f) {
                            kx4Var.g(false);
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
        textView.setTypeface(am.o());
        Drawable mutate = context.getResources().getDrawable(2131231259).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(am.M(4.0f));
        textView.setPadding(0, am.m, am.M(10.0f), 0);
        d72Var.addView(textView, b1f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, b1f.e(-1, -1, 119));
        ye9 ye9Var = new ye9(context, e83Var);
        this.n = ye9Var;
        ye9Var.setLayoutManager(new gb5(3));
        cx4 cx4Var = new cx4(this);
        this.r = cx4Var;
        ye9Var.setAdapter(cx4Var);
        ye9Var.setOnScrollListener(new bx4(this, (byte) 1));
        ye9Var.setClipToPadding(true);
        float f3 = 10.0f;
        ye9Var.i(new ks1((byte) 5));
        frameLayout.addView(ye9Var, b1f.e(-1, -1, 119));
        rn2 rn2Var = new rn2(context, e83Var, (byte) 1);
        rn2Var.setViewType(2);
        rn2Var.setAlpha(0.0f);
        rn2Var.setVisibility(8);
        frameLayout.addView(rn2Var, b1f.e(-1, -1, 119));
        gbb gbbVar = new gbb(context, rn2Var, 11, e83Var);
        this.s = gbbVar;
        gbbVar.d.setTextSize(1, 16.0f);
        hxb.X(gbbVar.d, jwb.y6, e83Var);
        gbbVar.d.setTypeface(null);
        gbbVar.d.setText(jh6.M0(2131745416, null));
        this.w = new f36(this, false, new fm3(this, (byte) 10));
        frameLayout.addView(gbbVar, b1f.e(-1, -1, 119));
        ye9Var.setEmptyView(gbbVar);
        t7 a = x.a(0, 2131232512);
        a.N();
        a.I = new ln0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(jh6.M0(2131745417, null));
        ye9Var.setOnItemClickListener(new me9(this) {
            public final kx4 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                qkc qkcVar;
                byte b = r2;
                Bitmap bitmap = null;
                kx4 kx4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = kx4Var.k0;
                        ArrayList arrayList3 = kx4Var.c0;
                        if (i2 >= 2 && kx4Var.a0 != null && (view instanceof gx4)) {
                            gx4 gx4Var = (gx4) view;
                            int i3 = i2 - 2;
                            if (kx4Var.d0) {
                                if (i3 == 0) {
                                    kx4Var.f(kx4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (kx4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    kgb kgbVar = (kgb) arrayList3.get(i3);
                                    qkc qkcVar2 = kx4Var.a0;
                                    if (kgbVar.K) {
                                        bitmap = kx4.e(gx4Var);
                                    }
                                    qkcVar2.a(kgbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < kx4Var.g0.size()) {
                                vt6 vt6Var = (vt6) kx4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !kx4Var.R) {
                                    qkc qkcVar3 = kx4Var.a0;
                                    if (vt6Var.b && !vt6Var.d()) {
                                        bitmap = kx4.e(gx4Var);
                                    }
                                    qkcVar3.a(vt6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(vt6Var)) {
                                    arrayList2.remove(vt6Var);
                                } else if (arrayList2.size() + 1 > kx4Var.S) {
                                    int i4 = -kx4Var.O;
                                    kx4Var.O = i4;
                                    am.D3(i4, gx4Var, null);
                                    gy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(vt6Var);
                                }
                                am.Y3(kx4Var.d);
                                kx4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        cx4 cx4Var2 = kx4Var.r;
                        t7 t7Var = kx4Var.H;
                        if (t7Var != null) {
                            am.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < cx4Var2.c.size() && (qkcVar = kx4Var.a0) != null) {
                            qkcVar.a(cx4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = li7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                kgb kgbVar = (kgb) obj;
                if (!kgbVar.g && !kgbVar.w) {
                    this.c0.add(kgbVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            hxb.h(jwb.h5, e83Var, linearLayout);
            linearLayout.setPadding(am.M(10.0f), am.M(10.0f), am.M(10.0f), am.M(am.n > 0 ? 0.0f : f3) + am.n);
            addView(linearLayout, b1f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(am.M(32.0f));
            linearLayout.setVisibility(8);
            l61 l61Var = new l61(e83Var, context, true);
            l61Var.setRoundRadius(24);
            this.K = l61Var;
            l61Var.i(jh6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(l61Var, b1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                l61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final kx4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        kx4 kx4Var = this.b;
                        switch (b) {
                            case 0:
                                if (kx4Var.J.getAlpha() >= 0.25f) {
                                    kx4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                kx4Var.g(false);
                                return;
                            case 2:
                                kx4Var.G.U(null, null);
                                return;
                            default:
                                if (kx4Var.J.getAlpha() >= 0.25f) {
                                    kx4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            l61 l61Var2 = new l61(e83Var, context, z3);
            l61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            wo2 wo2Var = new wo2(2131231949, 0);
            wo2Var.r = -am.M(1.33f);
            wo2Var.s = am.M(0.66f);
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) jh6.M0(2131744355, null));
            l61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(l61Var2, b1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            l61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final kx4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    kx4 kx4Var = this.b;
                    switch (b) {
                        case 0:
                            if (kx4Var.J.getAlpha() >= 0.25f) {
                                kx4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            kx4Var.g(false);
                            return;
                        case 2:
                            kx4Var.G.U(null, null);
                            return;
                        default:
                            if (kx4Var.J.getAlpha() >= 0.25f) {
                                kx4Var.g(false);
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
            int M = am.M(56.0f);
            int i3 = jwb.Di;
            ShapeDrawable K = jwb.K(M, jwb.w0(i3, e83Var));
            dxb M2 = hxb.M(i3);
            imageView.setBackground(K);
            hxb.j(imageView, K, M2, null, e83Var);
            n7f.b(imageView, 0.1f, 1.5f);
            addView(imageView, b1f.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final kx4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    kx4 kx4Var = this.b;
                    switch (b) {
                        case 0:
                            if (kx4Var.J.getAlpha() >= 0.25f) {
                                kx4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            kx4Var.g(false);
                            return;
                        case 2:
                            kx4Var.G.U(null, null);
                            return;
                        default:
                            if (kx4Var.J.getAlpha() >= 0.25f) {
                                kx4Var.g(false);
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
        dq dqVar = this.h0;
        if (zx4.n != null) {
            vx4Var = zx4.n.d;
        } else {
            vx4Var = null;
        }
        dqVar.q(vx4Var, new ul4((byte) 20));
        if (lt6Var2 != null && lt6Var2 != m0) {
            lt6Var2 = this.h0.f(lt6Var2);
        }
        i();
        if (lt6Var2 != null && (lt6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = lt6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                lt6Var2 = (lt6) this.j0.get(0);
                this.f0 = lt6Var2;
            } else {
                lt6Var2 = (lt6) this.h0.f;
                this.f0 = lt6Var2;
            }
        }
        this.g0 = b(lt6Var2);
        j();
        lt6 lt6Var3 = this.f0;
        if (lt6Var3 == ((lt6) this.h0.f)) {
            this.E.setText(jh6.M0(2131752197, null));
            return;
        }
        lt6 lt6Var4 = m0;
        TextView textView2 = this.E;
        if (lt6Var3 == lt6Var4) {
            textView2.setText(jh6.M0(2131744252, null));
        } else {
            textView2.setText(lt6Var3.c);
        }
    }

    public static void d(kx4 kx4Var, vx4 vx4Var) {
        dq dqVar = kx4Var.h0;
        ArrayList arrayList = kx4Var.k0;
        if (dqVar.q(vx4Var, new ul4((byte) 18))) {
            kx4Var.i();
            lt6 lt6Var = kx4Var.f0;
            if (lt6Var == null) {
                ArrayList arrayList2 = kx4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    lt6Var = (lt6) kx4Var.j0.get(0);
                    kx4Var.f0 = lt6Var;
                } else {
                    lt6Var = (lt6) dqVar.f;
                    kx4Var.f0 = lt6Var;
                }
            } else if (lt6Var != m0) {
                lt6Var = dqVar.f(lt6Var);
                if (lt6Var == null) {
                    lt6Var = (lt6) dqVar.f;
                }
                kx4Var.f0 = lt6Var;
            }
            kx4Var.g0 = kx4Var.b(lt6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof vt6) && ((w64) dqVar.a).R((vt6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            kx4Var.j();
            ex4 ex4Var = kx4Var.f;
            if (ex4Var != null) {
                ex4Var.f();
            }
        }
    }

    public static Bitmap e(gx4 gx4Var) {
        Bitmap bitmap;
        if (gx4Var != null && (bitmap = gx4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(lt6 lt6Var) {
        if (lt6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = lt6Var.e;
        sw4 sw4Var = lt6Var.f;
        boolean z = this.M;
        int i = 0;
        if (sw4Var != null) {
            if (!z) {
                return abstractList;
            }
            vw4[] vw4VarArr = sw4Var.e;
            vw4[] vw4VarArr2 = new vw4[vw4VarArr.length];
            int length = vw4VarArr.length;
            int i2 = 0;
            while (i < length) {
                vw4 vw4Var = vw4VarArr[i];
                if (!vw4Var.c) {
                    vw4VarArr2[i2] = vw4Var;
                    i2++;
                }
                i++;
            }
            w64 w64Var = (w64) this.h0.a;
            if (i2 != vw4VarArr.length) {
                vw4VarArr = (vw4[]) Arrays.copyOf(vw4VarArr2, i2);
            }
            return new mx4(vw4VarArr, w64Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            vt6 vt6Var = (vt6) abstractList.get(i);
            if (!z || !vt6Var.b) {
                arrayList.add(vt6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.D5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = li7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    kgb kgbVar = (kgb) obj;
                    if (!kgbVar.g && !kgbVar.w) {
                        arrayList.add(kgbVar);
                    }
                }
            }
            i();
            j();
            ex4 ex4Var = this.f;
            if (ex4Var != null) {
                ex4Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= j10.d(32.0f, a.getCurrentActionBarHeight() + am.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float d = this.T.d(z);
        float U1 = am.U1(h, 0.0f, d);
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
        RectF rectF = am.P;
        rectF.set(0.0f, U1, getWidth(), am.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, am.M(14.0f), am.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, U1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(lt6 lt6Var, boolean z) {
        this.f0 = lt6Var;
        this.g0 = b(lt6Var);
        this.k0.clear();
        j();
        lt6 lt6Var2 = this.f0;
        lt6 lt6Var3 = (lt6) this.h0.f;
        TextView textView = this.E;
        if (lt6Var2 == lt6Var3) {
            textView.setText(jh6.M0(2131752197, null));
        } else if (lt6Var2 == m0) {
            textView.setText(jh6.M0(2131744252, null));
        } else {
            textView.setText(lt6Var2.c);
        }
        this.f.f();
        js0 js0Var = this.e;
        if (z) {
            ra6 ra6Var = new ra6(getContext(), 2);
            ra6Var.a = 1;
            ra6Var.p = am.M(16.0f) + (-a.getCurrentActionBarHeight());
            js0Var.v0(ra6Var);
            return;
        }
        js0Var.g1(1, am.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        gx4 gx4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((vt6) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    bv bvVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        vt6 vt6Var = (vt6) obj;
                        if (vt6Var.b && !vt6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < bvVar.getChildCount()) {
                                    View childAt = bvVar.getChildAt(i2);
                                    if (childAt instanceof gx4) {
                                        gx4Var = (gx4) childAt;
                                        if (gx4Var.T == vt6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    gx4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(gx4Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        am.Y3(bvVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (am.q.y * 0.35f);
    }

    public lt6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752080;
        }
        return jh6.M0(i, null);
    }

    public final int h() {
        int padding;
        bv bvVar = this.d;
        if (bvVar != null && bvVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < bvVar.getChildCount(); i2++) {
                View childAt = bvVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (bvVar == null) {
            return padding;
        }
        return am.X1(bvVar.getAlpha(), 0, padding);
    }

    public final void i() {
        vc vcVar;
        d72 d72Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = d72Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new xw4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        lt6 lt6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), lt6Var);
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
            lt6 lt6Var2 = (lt6) this.j0.get(i);
            e83 e83Var = this.b;
            if (lt6Var2 == lt6Var) {
                vcVar = new vc(getContext(), lt6Var2.d, jh6.N0("StoryDraftsAlbum"), arrayList3.size(), e83Var);
            } else {
                List b = b(lt6Var2);
                if (!b.isEmpty()) {
                    vcVar = new vc(getContext(), lt6Var2.d, lt6Var2.c, b.size(), e83Var);
                }
            }
            d72Var.getPopupLayout().addView(vcVar);
            vcVar.setOnClickListener(new sg3(this, lt6Var2, (byte) 19));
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
                M = -am.n;
            } else {
                M = am.M(8.0f);
            }
            zr8.t(scaleY.translationY(M), r63.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            l61 l61Var = this.K;
            if (l61Var != null) {
                l61Var.i(jh6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int M2 = am.M(10.0f);
            int M3 = am.M(10.0f);
            int M4 = am.M(10.0f);
            if (am.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(M2, M3, M4, am.M(f6) + am.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = am.M(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(r63.h).setDuration(320L).setListener(new ri4((byte) 3, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        zx4 a = zx4.a();
        ArrayList arrayList = a.c;
        wx4 wx4Var = this.i0;
        if (!arrayList.contains(wx4Var)) {
            arrayList.add(wx4Var);
        }
        vx4 vx4Var = a.d;
        if (vx4Var != null) {
            d(this, vx4Var);
        }
        ru7.f(this.a).b(this, ru7.D5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zx4.a().c(this.i0);
        ru7.f(this.a).n(this, ru7.D5);
        gx4.f0.clear();
        gx4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = gx4.d0;
            if (i < arrayList.size()) {
                ((dr3) arrayList.get(i)).cleanupQueue();
                ((dr3) arrayList.get(i)).recycle();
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
        int currentActionBarHeight = a.getCurrentActionBarHeight() + am.m;
        bv bvVar = this.d;
        bvVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = am.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + am.m;
        int M3 = am.M(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            M = 0;
        } else {
            if (am.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            M = am.M(i3 + 114);
        }
        bvVar.setPadding(M2, currentActionBarHeight2, M3, M + am.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-am.n);
        }
        if (linearLayout != null) {
            int M4 = am.M(10.0f);
            int M5 = am.M(10.0f);
            int M6 = am.M(10.0f);
            if (am.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(M4, M5, M6, am.M(f2) + am.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + am.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = am.n;
        int i4 = am.m;
        int M7 = am.M(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i4, M7, 0);
        if (!am.R1()) {
            Point point = am.q;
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
            am.Y3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(qkc qkcVar) {
        this.a0 = qkcVar;
    }

    public void setOnSelectMultipleListener(skc skcVar) {
        this.b0 = skcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
