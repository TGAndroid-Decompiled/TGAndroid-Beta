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
public abstract class g35 extends FrameLayout implements r28 {
    public static final b17 p0 = new b17();
    public final TextView H;
    public final Drawable I;
    public final a92 J;
    public final t7 K;
    public final ImageView L;
    public final LinearLayout M;
    public final d81 N;
    public boolean O;
    public final boolean P;
    public final boolean Q;
    public int R;
    public final float S;
    public final boolean T;
    public boolean U;
    public int V;
    public final io W;
    public final int a;
    public boolean a0;
    public final ab3 b;
    public boolean b0;
    public final Paint c;
    public Runnable c0;
    public final ew d;
    public vwc d0;
    public final u52 e;
    public xwc e0;
    public final a35 f;
    public final ArrayList f0;
    public boolean g0;
    public final FrameLayout h;
    public boolean h0;
    public b17 i0;
    public List j0;
    public final fr k0;
    public final s35 l0;
    public ArrayList m0;
    public final un9 n;
    public final ArrayList n0;
    public b6 o0;
    public final y25 r;
    public final plb s;
    public final pa6 w;
    public boolean x;
    public final a y;

    public g35(int i, Context context, ab3 ab3Var, b17 b17Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        r35 r35Var;
        b17 b17Var2 = b17Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.R = -2;
        this.W = new io(this, 0L, 350L, k93.h);
        this.b0 = true;
        ArrayList arrayList = new ArrayList();
        this.f0 = arrayList;
        this.k0 = new fr((byte) 5);
        this.l0 = new s35(new WeakReference(this), new hr4((byte) 23));
        this.n0 = new ArrayList();
        this.S = f;
        this.a = i;
        this.b = ab3Var;
        this.P = z;
        this.Q = z2;
        this.T = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(cn.M(2.33f), 0.0f, cn.M(-0.4f), 134217728);
        ew ewVar = new ew(this, context, ab3Var, (byte) 22);
        this.d = ewVar;
        ewVar.setItemSelectorColorProvider(new hr4((byte) 25));
        a35 a35Var = new a35(this);
        this.f = a35Var;
        ewVar.setAdapter(a35Var);
        u52 u52Var = new u52(this);
        this.e = u52Var;
        ewVar.setLayoutManager(u52Var);
        ewVar.setFastScrollEnabled(1);
        ewVar.setFastScrollVisible(true);
        ewVar.getFastScroll().setAlpha(0.0f);
        u52Var.O = new vt0(this, (byte) 7);
        ewVar.i(new wm3((byte) 5));
        ewVar.setClipToPadding(false);
        addView(ewVar, eff.e(-1, -1, 119));
        ewVar.setOnItemClickListener(new in9(this) {
            public final g35 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                vwc vwcVar;
                byte b = r2;
                Bitmap bitmap = null;
                g35 g35Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = g35Var.n0;
                        ArrayList arrayList3 = g35Var.f0;
                        if (i2 >= 2 && g35Var.d0 != null && (view instanceof c35)) {
                            c35 c35Var = (c35) view;
                            int i3 = i2 - 2;
                            if (g35Var.g0) {
                                if (i3 == 0) {
                                    g35Var.f(g35.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (g35Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    crb crbVar = (crb) arrayList3.get(i3);
                                    vwc vwcVar2 = g35Var.d0;
                                    if (crbVar.K) {
                                        bitmap = g35.e(c35Var);
                                    }
                                    vwcVar2.a(crbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < g35Var.j0.size()) {
                                l17 l17Var = (l17) g35Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !g35Var.U) {
                                    vwc vwcVar3 = g35Var.d0;
                                    if (l17Var.b && !l17Var.d()) {
                                        bitmap = g35.e(c35Var);
                                    }
                                    vwcVar3.a(l17Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(l17Var)) {
                                    arrayList2.remove(l17Var);
                                } else if (arrayList2.size() + 1 > g35Var.V) {
                                    int i4 = -g35Var.R;
                                    g35Var.R = i4;
                                    cn.E3(i4, c35Var, null);
                                    sz0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(l17Var);
                                }
                                cn.Z3(g35Var.d);
                                g35Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        y25 y25Var = g35Var.r;
                        t7 t7Var = g35Var.K;
                        if (t7Var != null) {
                            cn.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < y25Var.c.size() && (vwcVar = g35Var.d0) != null) {
                            vwcVar.a(y25Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        ewVar.setOnItemLongClickListener(new yx3(this, (byte) 28));
        ewVar.setOnScrollListener(new x25(this, (byte) 0));
        a aVar = new a(context, ab3Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231249);
        aVar.L(436207615, false);
        aVar.M(-1, false);
        aVar.M(-1, true);
        addView(aVar, eff.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new zk2(this, (byte) 19));
        s6 z4 = aVar.z();
        a92 a92Var = new a92(this, context, z4, ab3Var, (byte) 1);
        this.J = a92Var;
        a92Var.setSubMenuOpenSide(1);
        if (cn.S1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(a92Var, 0, eff.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        a92Var.setOnClickListener(new View.OnClickListener(this) {
            public final g35 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g35 g35Var = this.b;
                switch (b) {
                    case 0:
                        if (g35Var.M.getAlpha() >= 0.25f) {
                            g35Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        g35Var.g(false);
                        return;
                    case 2:
                        g35Var.J.U(null, null);
                        return;
                    default:
                        if (g35Var.M.getAlpha() >= 0.25f) {
                            g35Var.g(false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        textView.setTypeface(cn.o());
        Drawable mutate = context.getResources().getDrawable(2131231262).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(cn.M(4.0f));
        textView.setPadding(0, cn.m, cn.M(10.0f), 0);
        a92Var.addView(textView, eff.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, eff.e(-1, -1, 119));
        un9 un9Var = new un9(context, ab3Var);
        this.n = un9Var;
        float f3 = 10.0f;
        un9Var.setLayoutManager(new wh5(3));
        y25 y25Var = new y25(this);
        this.r = y25Var;
        un9Var.setAdapter(y25Var);
        un9Var.setOnScrollListener(new x25(this, (byte) 1));
        un9Var.setClipToPadding(true);
        un9Var.i(new wm3((byte) 4));
        frameLayout.addView(un9Var, eff.e(-1, -1, 119));
        gq2 gq2Var = new gq2(context, ab3Var, (byte) 1);
        gq2Var.setViewType(2);
        gq2Var.setAlpha(0.0f);
        gq2Var.setVisibility(8);
        frameLayout.addView(gq2Var, eff.e(-1, -1, 119));
        plb plbVar = new plb(context, gq2Var, 11, ab3Var);
        this.s = plbVar;
        plbVar.d.setTextSize(1, 16.0f);
        f8c.X(plbVar.d, d7c.s6, ab3Var);
        plbVar.d.setTypeface(null);
        plbVar.d.setText(uo6.M0(2131745322, null));
        this.w = new pa6(this, false, new jq3(this, (byte) 10));
        frameLayout.addView(plbVar, eff.e(-1, -1, 119));
        un9Var.setEmptyView(plbVar);
        t7 a = z4.a(0, 2131232517);
        a.N();
        a.L = new bp0(this);
        this.K = a;
        a.setVisibility(8);
        a.setSearchFieldHint(uo6.M0(2131745323, null));
        un9Var.setOnItemClickListener(new in9(this) {
            public final g35 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                vwc vwcVar;
                byte b = r2;
                Bitmap bitmap = null;
                g35 g35Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = g35Var.n0;
                        ArrayList arrayList3 = g35Var.f0;
                        if (i2 >= 2 && g35Var.d0 != null && (view instanceof c35)) {
                            c35 c35Var = (c35) view;
                            int i3 = i2 - 2;
                            if (g35Var.g0) {
                                if (i3 == 0) {
                                    g35Var.f(g35.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (g35Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    crb crbVar = (crb) arrayList3.get(i3);
                                    vwc vwcVar2 = g35Var.d0;
                                    if (crbVar.K) {
                                        bitmap = g35.e(c35Var);
                                    }
                                    vwcVar2.a(crbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < g35Var.j0.size()) {
                                l17 l17Var = (l17) g35Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !g35Var.U) {
                                    vwc vwcVar3 = g35Var.d0;
                                    if (l17Var.b && !l17Var.d()) {
                                        bitmap = g35.e(c35Var);
                                    }
                                    vwcVar3.a(l17Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(l17Var)) {
                                    arrayList2.remove(l17Var);
                                } else if (arrayList2.size() + 1 > g35Var.V) {
                                    int i4 = -g35Var.R;
                                    g35Var.R = i4;
                                    cn.E3(i4, c35Var, null);
                                    sz0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(l17Var);
                                }
                                cn.Z3(g35Var.d);
                                g35Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        y25 y25Var2 = g35Var.r;
                        t7 t7Var = g35Var.K;
                        if (t7Var != null) {
                            cn.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < y25Var2.c.size() && (vwcVar = g35Var.d0) != null) {
                            vwcVar.a(y25Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = cq7.w1(i).S1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                crb crbVar = (crb) obj;
                if (!crbVar.g && !crbVar.w) {
                    this.f0.add(crbVar);
                }
            }
        }
        if (z2) {
            this.L = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.M = linearLayout;
            linearLayout.setOrientation(1);
            f8c.h(d7c.b5, ab3Var, linearLayout);
            linearLayout.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(cn.n > 0 ? 0.0f : f3) + cn.n);
            addView(linearLayout, eff.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(cn.M(32.0f));
            linearLayout.setVisibility(8);
            d81 d81Var = new d81(ab3Var, context, true);
            d81Var.setRoundRadius(24);
            this.N = d81Var;
            d81Var.i(uo6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(d81Var, eff.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                d81Var.setOnClickListener(new View.OnClickListener(this) {
                    public final g35 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        g35 g35Var = this.b;
                        switch (b) {
                            case 0:
                                if (g35Var.M.getAlpha() >= 0.25f) {
                                    g35Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                g35Var.g(false);
                                return;
                            case 2:
                                g35Var.J.U(null, null);
                                return;
                            default:
                                if (g35Var.M.getAlpha() >= 0.25f) {
                                    g35Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            d81 d81Var2 = new d81(ab3Var, context, z3);
            d81Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            nr2 nr2Var = new nr2(2131231954, 0);
            nr2Var.r = -cn.M(1.33f);
            nr2Var.s = cn.M(0.66f);
            spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) uo6.M0(2131744232, null));
            d81Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(d81Var2, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            d81Var2.setOnClickListener(new View.OnClickListener(this) {
                public final g35 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    g35 g35Var = this.b;
                    switch (b) {
                        case 0:
                            if (g35Var.M.getAlpha() >= 0.25f) {
                                g35Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            g35Var.g(false);
                            return;
                        case 2:
                            g35Var.J.U(null, null);
                            return;
                        default:
                            if (g35Var.M.getAlpha() >= 0.25f) {
                                g35Var.g(false);
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            this.M = null;
            this.N = null;
            ImageView imageView = new ImageView(context);
            this.L = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231204);
            int M = cn.M(56.0f);
            int i3 = d7c.xi;
            ShapeDrawable I = d7c.I(M, d7c.u0(i3, ab3Var));
            b8c M2 = f8c.M(i3);
            imageView.setBackground(I);
            f8c.j(imageView, I, M2, null, ab3Var);
            slf.b(imageView, 0.1f, 1.5f);
            addView(imageView, eff.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final g35 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    g35 g35Var = this.b;
                    switch (b) {
                        case 0:
                            if (g35Var.M.getAlpha() >= 0.25f) {
                                g35Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            g35Var.g(false);
                            return;
                        case 2:
                            g35Var.J.U(null, null);
                            return;
                        default:
                            if (g35Var.M.getAlpha() >= 0.25f) {
                                g35Var.g(false);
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
        fr frVar = this.k0;
        if (v35.n != null) {
            r35Var = v35.n.d;
        } else {
            r35Var = null;
        }
        frVar.q(r35Var, new hr4((byte) 24));
        if (b17Var2 != null && b17Var2 != p0) {
            b17Var2 = this.k0.f(b17Var2);
        }
        i();
        if (b17Var2 != null && (b17Var2 != p0 || this.f0.size() > 0)) {
            this.i0 = b17Var2;
        } else {
            ArrayList arrayList3 = this.m0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                b17Var2 = (b17) this.m0.get(0);
                this.i0 = b17Var2;
            } else {
                b17Var2 = (b17) this.k0.f;
                this.i0 = b17Var2;
            }
        }
        this.j0 = b(b17Var2);
        j();
        b17 b17Var3 = this.i0;
        if (b17Var3 == ((b17) this.k0.f)) {
            this.H.setText(uo6.M0(2131752162, null));
            return;
        }
        b17 b17Var4 = p0;
        TextView textView2 = this.H;
        if (b17Var3 == b17Var4) {
            textView2.setText(uo6.M0(2131744129, null));
        } else {
            textView2.setText(b17Var3.c);
        }
    }

    public static void d(g35 g35Var, r35 r35Var) {
        fr frVar = g35Var.k0;
        ArrayList arrayList = g35Var.n0;
        if (frVar.q(r35Var, new hr4((byte) 22))) {
            g35Var.i();
            b17 b17Var = g35Var.i0;
            if (b17Var == null) {
                ArrayList arrayList2 = g35Var.m0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    b17Var = (b17) g35Var.m0.get(0);
                    g35Var.i0 = b17Var;
                } else {
                    b17Var = (b17) frVar.f;
                    g35Var.i0 = b17Var;
                }
            } else if (b17Var != p0) {
                b17Var = frVar.f(b17Var);
                if (b17Var == null) {
                    b17Var = (b17) frVar.f;
                }
                g35Var.i0 = b17Var;
            }
            g35Var.j0 = g35Var.b(b17Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof l17) && ((sp4) frVar.a).D((l17) obj) == null) {
                    arrayList.remove(size);
                }
            }
            g35Var.j();
            a35 a35Var = g35Var.f;
            if (a35Var != null) {
                a35Var.f();
            }
        }
    }

    public static Bitmap e(c35 c35Var) {
        Bitmap bitmap;
        if (c35Var != null && (bitmap = c35Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(b17 b17Var) {
        if (b17Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = b17Var.e;
        p25 p25Var = b17Var.f;
        boolean z = this.P;
        int i = 0;
        if (p25Var != null) {
            if (!z) {
                return abstractList;
            }
            s25[] s25VarArr = p25Var.e;
            s25[] s25VarArr2 = new s25[s25VarArr.length];
            int length = s25VarArr.length;
            int i2 = 0;
            while (i < length) {
                s25 s25Var = s25VarArr[i];
                if (!s25Var.c) {
                    s25VarArr2[i2] = s25Var;
                    i2++;
                }
                i++;
            }
            sp4 sp4Var = (sp4) this.k0.a;
            if (i2 != s25VarArr.length) {
                s25VarArr = (s25[]) Arrays.copyOf(s25VarArr2, i2);
            }
            return new i35(s25VarArr, sp4Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            l17 l17Var = (l17) abstractList.get(i);
            if (!z || !l17Var.b) {
                arrayList.add(l17Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.H5) {
            ArrayList arrayList = this.f0;
            arrayList.clear();
            if (!this.P) {
                ArrayList arrayList2 = cq7.w1(this.a).S1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    crb crbVar = (crb) obj;
                    if (!crbVar.g && !crbVar.w) {
                        arrayList.add(crbVar);
                    }
                }
            }
            i();
            j();
            a35 a35Var = this.f;
            if (a35Var != null) {
                a35Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= y50.d(32.0f, a.getCurrentActionBarHeight() + cn.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float e = this.W.e(z);
        float V1 = cn.V1(h, 0.0f, e);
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
            aVar.setAlpha(e);
            if (e <= 0.0f) {
                i = 8;
            }
            if (aVar.getVisibility() != i) {
                aVar.setVisibility(i);
            }
        }
        b6 b6Var = this.o0;
        if (b6Var != null) {
            b6Var.setAlpha(1.0f - e);
        }
        RectF rectF = cn.P;
        rectF.set(0.0f, V1, getWidth(), cn.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, cn.M(14.0f), cn.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, V1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(b17 b17Var, boolean z) {
        this.i0 = b17Var;
        this.j0 = b(b17Var);
        this.n0.clear();
        j();
        b17 b17Var2 = this.i0;
        b17 b17Var3 = (b17) this.k0.f;
        TextView textView = this.H;
        if (b17Var2 == b17Var3) {
            textView.setText(uo6.M0(2131752162, null));
        } else if (b17Var2 == p0) {
            textView.setText(uo6.M0(2131744129, null));
        } else {
            textView.setText(b17Var2.c);
        }
        this.f.f();
        u52 u52Var = this.e;
        if (z) {
            di6 di6Var = new di6(getContext(), 2);
            di6Var.a = 1;
            di6Var.p = cn.M(16.0f) + (-a.getCurrentActionBarHeight());
            u52Var.v0(di6Var);
            return;
        }
        u52Var.g1(1, cn.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        c35 c35Var;
        if (this.e0 != null) {
            ArrayList arrayList = this.n0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.d0.a((l17) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    ew ewVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        l17 l17Var = (l17) obj;
                        if (l17Var.b && !l17Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < ewVar.getChildCount()) {
                                    View childAt = ewVar.getChildAt(i2);
                                    if (childAt instanceof c35) {
                                        c35Var = (c35) childAt;
                                        if (c35Var.W == l17Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    c35Var = null;
                                    break;
                                }
                            }
                            bitmap = e(c35Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.e0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        cn.Z3(ewVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (cn.q.y * 0.35f);
    }

    public b17 getSelectedAlbum() {
        return this.i0;
    }

    public String getTitle() {
        int i;
        if (this.P) {
            i = 2131754421;
        } else {
            i = 2131752044;
        }
        return uo6.M0(i, null);
    }

    public final int h() {
        int padding;
        ew ewVar = this.d;
        if (ewVar != null && ewVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < ewVar.getChildCount(); i2++) {
                View childAt = ewVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (ewVar == null) {
            return padding;
        }
        return cn.Y1(ewVar.getAlpha(), 0, padding);
    }

    public final void i() {
        xd xdVar;
        a92 a92Var = this.J;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = a92Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.k0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.m0 = arrayList2;
        Collections.sort(arrayList2, new u25(arrayList, (byte) 0));
        ArrayList arrayList3 = this.f0;
        boolean isEmpty = arrayList3.isEmpty();
        b17 b17Var = p0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.m0;
            arrayList4.add(!arrayList4.isEmpty(), b17Var);
        }
        boolean isEmpty2 = this.m0.isEmpty();
        TextView textView = this.H;
        if (isEmpty2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.I, (Drawable) null);
        int size = this.m0.size();
        for (int i = 0; i < size; i++) {
            b17 b17Var2 = (b17) this.m0.get(i);
            ab3 ab3Var = this.b;
            if (b17Var2 == b17Var) {
                xdVar = new xd(getContext(), b17Var2.d, uo6.N0("StoryDraftsAlbum"), arrayList3.size(), ab3Var);
            } else {
                List b = b(b17Var2);
                if (!b.isEmpty()) {
                    xdVar = new xd(getContext(), b17Var2.d, b17Var2.c, b.size(), ab3Var);
                }
            }
            a92Var.getPopupLayout().addView(xdVar);
            xdVar.setOnClickListener(new wk3(this, b17Var2, (byte) 19));
        }
    }

    public final void j() {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2 = this.m0;
        boolean z2 = true;
        if (arrayList2 != null && !arrayList2.isEmpty() && this.m0.get(0) == this.i0 && this.f0.size() > 2) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z || (this.i0 != p0 && ((arrayList = this.m0) == null || arrayList.isEmpty() || this.m0.get(0) != this.i0))) {
            z2 = false;
        }
        this.h0 = z2;
    }

    public final void k() {
        float f;
        float f2;
        int M;
        ArrayList arrayList = this.n0;
        boolean isEmpty = arrayList.isEmpty();
        boolean z = !isEmpty;
        float f3 = 0.0f;
        float f4 = 1.0f;
        ImageView imageView = this.L;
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
                M = -cn.n;
            } else {
                M = cn.M(8.0f);
            }
            k09.u(scaleY.translationY(M), k93.h, 320L);
        }
        LinearLayout linearLayout = this.M;
        if (linearLayout != null) {
            d81 d81Var = this.N;
            if (d81Var != null) {
                d81Var.i(uo6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int M2 = cn.M(10.0f);
            int M3 = cn.M(10.0f);
            int M4 = cn.M(10.0f);
            if (cn.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(M2, M3, M4, cn.M(f6) + cn.n);
            if (this.a0 != z) {
                this.a0 = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = cn.M(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(k93.h).setDuration(320L).setListener(new wp4((byte) 2, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        v35 a = v35.a();
        ArrayList arrayList = a.c;
        s35 s35Var = this.l0;
        if (!arrayList.contains(s35Var)) {
            arrayList.add(s35Var);
        }
        r35 r35Var = a.d;
        if (r35Var != null) {
            d(this, r35Var);
        }
        v28.f(this.a).b(this, v28.H5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v35.a().c(this.l0);
        v28.f(this.a).n(this, v28.H5);
        c35.i0.clear();
        c35.j0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = c35.g0;
            if (i < arrayList.size()) {
                ((ov3) arrayList.get(i)).cleanupQueue();
                ((ov3) arrayList.get(i)).recycle();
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
        int currentActionBarHeight = a.getCurrentActionBarHeight() + cn.m;
        ew ewVar = this.d;
        ewVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = cn.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + cn.m;
        int M3 = cn.M(1.0f);
        LinearLayout linearLayout = this.M;
        if (linearLayout == null) {
            M = 0;
        } else {
            if (cn.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            M = cn.M(i3 + 114);
        }
        ewVar.setPadding(M2, currentActionBarHeight2, M3, M + cn.n);
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setTranslationY(-cn.n);
        }
        if (linearLayout != null) {
            int M4 = cn.M(10.0f);
            int M5 = cn.M(10.0f);
            int M6 = cn.M(10.0f);
            if (cn.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(M4, M5, M6, cn.M(f2) + cn.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + cn.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = cn.n;
        int i4 = cn.m;
        int M7 = cn.M(10.0f);
        TextView textView = this.H;
        textView.setPadding(0, i4, M7, 0);
        if (!cn.S1()) {
            Point point = cn.q;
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
        this.V = i;
    }

    public void setMultipleOnClick(boolean z) {
        if (this.U != z) {
            this.U = z;
            cn.Z3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.c0 = runnable;
    }

    public void setOnSelectListener(vwc vwcVar) {
        this.d0 = vwcVar;
    }

    public void setOnSelectMultipleListener(xwc xwcVar) {
        this.e0 = xwcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
