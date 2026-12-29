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
public abstract class dz4 extends FrameLayout implements ax7 {
    public static final rv6 p0 = new rv6();
    public final TextView H;
    public final Drawable I;
    public final w62 J;
    public final r7 K;
    public final ImageView L;
    public final LinearLayout M;
    public final w61 N;
    public boolean O;
    public final boolean P;
    public final boolean Q;
    public int R;
    public final float S;
    public final boolean T;
    public boolean U;
    public int V;
    public final sn W;
    public final int a;
    public boolean a0;
    public final y73 b;
    public boolean b0;
    public final Paint c;
    public Runnable c0;
    public final ov d;
    public nbf d0;
    public final s32 e;
    public pbf e0;
    public final xy4 f;
    public final ArrayList f0;
    public boolean g0;
    public final FrameLayout h;
    public boolean h0;
    public rv6 i0;
    public List j0;
    public final qq k0;
    public final pz4 l0;
    public ArrayList m0;
    public final ch9 n;
    public final ArrayList n0;
    public a6 o0;
    public final vy4 r;
    public final scb s;
    public final o46 w;
    public boolean x;
    public final a y;

    public dz4(int i, Context context, y73 y73Var, rv6 rv6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        oz4 oz4Var;
        rv6 rv6Var2 = rv6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.R = -2;
        this.W = new sn(this, 0L, 350L, i63.h);
        this.b0 = true;
        ArrayList arrayList = new ArrayList();
        this.f0 = arrayList;
        this.k0 = new qq((byte) 5);
        this.l0 = new pz4(new WeakReference(this), new gn4((byte) 22));
        this.n0 = new ArrayList();
        this.S = f;
        this.a = i;
        this.b = y73Var;
        this.P = z;
        this.Q = z2;
        this.T = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(nm.M(2.33f), 0.0f, nm.M(-0.4f), 134217728);
        ov ovVar = new ov(this, context, y73Var, (byte) 22);
        this.d = ovVar;
        ovVar.setItemSelectorColorProvider(new gn4((byte) 24));
        xy4 xy4Var = new xy4(this);
        this.f = xy4Var;
        ovVar.setAdapter(xy4Var);
        s32 s32Var = new s32(this);
        this.e = s32Var;
        ovVar.setLayoutManager(s32Var);
        ovVar.setFastScrollEnabled(1);
        ovVar.setFastScrollVisible(true);
        ovVar.getFastScroll().setAlpha(0.0f);
        s32Var.O = new ts0(this, (byte) 8);
        ovVar.i(new uj3((byte) 5));
        ovVar.setClipToPadding(false);
        addView(ovVar, euh.e(-1, -1, 119));
        ovVar.setOnItemClickListener(new qg9(this) {
            public final dz4 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i2, View view) {
                nbf nbfVar;
                byte b = r2;
                Bitmap bitmap = null;
                dz4 dz4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = dz4Var.n0;
                        ArrayList arrayList3 = dz4Var.f0;
                        if (i2 >= 2 && dz4Var.d0 != null && (view instanceof zy4)) {
                            zy4 zy4Var = (zy4) view;
                            int i3 = i2 - 2;
                            if (dz4Var.g0) {
                                if (i3 == 0) {
                                    dz4Var.f(dz4.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (dz4Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    fib fibVar = (fib) arrayList3.get(i3);
                                    nbf nbfVar2 = dz4Var.d0;
                                    if (fibVar.K) {
                                        bitmap = dz4.e(zy4Var);
                                    }
                                    nbfVar2.a(fibVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < dz4Var.j0.size()) {
                                bw6 bw6Var = (bw6) dz4Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !dz4Var.U) {
                                    nbf nbfVar3 = dz4Var.d0;
                                    if (bw6Var.b && !bw6Var.d()) {
                                        bitmap = dz4.e(zy4Var);
                                    }
                                    nbfVar3.a(bw6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(bw6Var)) {
                                    arrayList2.remove(bw6Var);
                                } else if (arrayList2.size() + 1 > dz4Var.V) {
                                    int i4 = -dz4Var.R;
                                    dz4Var.R = i4;
                                    nm.F3(i4, zy4Var, null);
                                    oy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(bw6Var);
                                }
                                nm.a4(dz4Var.d);
                                dz4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        vy4 vy4Var = dz4Var.r;
                        r7 r7Var = dz4Var.K;
                        if (r7Var != null) {
                            nm.x1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < vy4Var.c.size() && (nbfVar = dz4Var.d0) != null) {
                            nbfVar.a(vy4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        ovVar.setOnItemLongClickListener(new uu3(this, (byte) 28));
        ovVar.setOnScrollListener(new uy4(this, (byte) 0));
        a aVar = new a(context, y73Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231249);
        aVar.L(436207615, false);
        aVar.M(-1, false);
        aVar.M(-1, true);
        addView(aVar, euh.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new gi2(this, (byte) 19));
        r6 y = aVar.y();
        w62 w62Var = new w62(this, context, y, y73Var, (byte) 1);
        this.J = w62Var;
        w62Var.setSubMenuOpenSide(1);
        if (nm.S1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(w62Var, 0, euh.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        w62Var.setOnClickListener(new View.OnClickListener(this) {
            public final dz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                dz4 dz4Var = this.b;
                switch (b) {
                    case 0:
                        if (dz4Var.M.getAlpha() >= 0.25f) {
                            dz4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        dz4Var.g(false);
                        return;
                    case 2:
                        dz4Var.J.V(null, null);
                        return;
                    default:
                        if (dz4Var.M.getAlpha() >= 0.25f) {
                            dz4Var.g(false);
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
        textView.setTypeface(nm.o());
        Drawable mutate = context.getResources().getDrawable(2131231262).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(nm.M(4.0f));
        textView.setPadding(0, nm.m, nm.M(10.0f), 0);
        w62Var.addView(textView, euh.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, euh.e(-1, -1, 119));
        ch9 ch9Var = new ch9(context, y73Var);
        this.n = ch9Var;
        ch9Var.setLayoutManager(new pd5(3));
        vy4 vy4Var = new vy4(this);
        this.r = vy4Var;
        ch9Var.setAdapter(vy4Var);
        ch9Var.setOnScrollListener(new uy4(this, (byte) 1));
        ch9Var.setClipToPadding(true);
        float f3 = 10.0f;
        ch9Var.i(new uj3((byte) 4));
        frameLayout.addView(ch9Var, euh.e(-1, -1, 119));
        mn2 mn2Var = new mn2(context, y73Var, (byte) 1);
        mn2Var.setViewType(2);
        mn2Var.setAlpha(0.0f);
        mn2Var.setVisibility(8);
        frameLayout.addView(mn2Var, euh.e(-1, -1, 119));
        scb scbVar = new scb(context, mn2Var, 11, y73Var);
        this.s = scbVar;
        scbVar.d.setTextSize(1, 16.0f);
        ane.X(scbVar.d, yle.s6, y73Var);
        scbVar.d.setTypeface(null);
        scbVar.d.setText(fj6.M0(2131745289, null));
        this.w = new o46(this, false, new fn3(this, (byte) 10));
        frameLayout.addView(scbVar, euh.e(-1, -1, 119));
        ch9Var.setEmptyView(scbVar);
        r7 a = y.a(0, 2131232517);
        a.O();
        a.L = new co0(this);
        this.K = a;
        a.setVisibility(8);
        a.setSearchFieldHint(fj6.M0(2131745290, null));
        ch9Var.setOnItemClickListener(new qg9(this) {
            public final dz4 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i2, View view) {
                nbf nbfVar;
                byte b = r2;
                Bitmap bitmap = null;
                dz4 dz4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = dz4Var.n0;
                        ArrayList arrayList3 = dz4Var.f0;
                        if (i2 >= 2 && dz4Var.d0 != null && (view instanceof zy4)) {
                            zy4 zy4Var = (zy4) view;
                            int i3 = i2 - 2;
                            if (dz4Var.g0) {
                                if (i3 == 0) {
                                    dz4Var.f(dz4.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (dz4Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    fib fibVar = (fib) arrayList3.get(i3);
                                    nbf nbfVar2 = dz4Var.d0;
                                    if (fibVar.K) {
                                        bitmap = dz4.e(zy4Var);
                                    }
                                    nbfVar2.a(fibVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < dz4Var.j0.size()) {
                                bw6 bw6Var = (bw6) dz4Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !dz4Var.U) {
                                    nbf nbfVar3 = dz4Var.d0;
                                    if (bw6Var.b && !bw6Var.d()) {
                                        bitmap = dz4.e(zy4Var);
                                    }
                                    nbfVar3.a(bw6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(bw6Var)) {
                                    arrayList2.remove(bw6Var);
                                } else if (arrayList2.size() + 1 > dz4Var.V) {
                                    int i4 = -dz4Var.R;
                                    dz4Var.R = i4;
                                    nm.F3(i4, zy4Var, null);
                                    oy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(bw6Var);
                                }
                                nm.a4(dz4Var.d);
                                dz4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        vy4 vy4Var2 = dz4Var.r;
                        r7 r7Var = dz4Var.K;
                        if (r7Var != null) {
                            nm.x1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < vy4Var2.c.size() && (nbfVar = dz4Var.d0) != null) {
                            nbfVar.a(vy4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = mk7.w1(i).S1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                fib fibVar = (fib) obj;
                if (!fibVar.g && !fibVar.w) {
                    this.f0.add(fibVar);
                }
            }
        }
        if (z2) {
            this.L = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.M = linearLayout;
            linearLayout.setOrientation(1);
            ane.h(yle.b5, y73Var, linearLayout);
            linearLayout.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(nm.n > 0 ? 0.0f : f3) + nm.n);
            addView(linearLayout, euh.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(nm.M(32.0f));
            linearLayout.setVisibility(8);
            w61 w61Var = new w61(y73Var, context, true);
            w61Var.setRoundRadius(24);
            this.N = w61Var;
            w61Var.i(fj6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(w61Var, euh.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                w61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final dz4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        dz4 dz4Var = this.b;
                        switch (b) {
                            case 0:
                                if (dz4Var.M.getAlpha() >= 0.25f) {
                                    dz4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                dz4Var.g(false);
                                return;
                            case 2:
                                dz4Var.J.V(null, null);
                                return;
                            default:
                                if (dz4Var.M.getAlpha() >= 0.25f) {
                                    dz4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            w61 w61Var2 = new w61(y73Var, context, z3);
            w61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            to2 to2Var = new to2(2131231954, 0);
            to2Var.r = -nm.M(1.33f);
            to2Var.s = nm.M(0.66f);
            spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.M0(2131744199, null));
            w61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(w61Var2, euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            w61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final dz4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    dz4 dz4Var = this.b;
                    switch (b) {
                        case 0:
                            if (dz4Var.M.getAlpha() >= 0.25f) {
                                dz4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            dz4Var.g(false);
                            return;
                        case 2:
                            dz4Var.J.V(null, null);
                            return;
                        default:
                            if (dz4Var.M.getAlpha() >= 0.25f) {
                                dz4Var.g(false);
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
            int M = nm.M(56.0f);
            int i3 = yle.xi;
            ShapeDrawable I = yle.I(M, yle.u0(i3, y73Var));
            wme M2 = ane.M(i3);
            imageView.setBackground(I);
            ane.j(imageView, I, M2, null, y73Var);
            u0i.b(imageView, 0.1f, 1.5f);
            addView(imageView, euh.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final dz4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    dz4 dz4Var = this.b;
                    switch (b) {
                        case 0:
                            if (dz4Var.M.getAlpha() >= 0.25f) {
                                dz4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            dz4Var.g(false);
                            return;
                        case 2:
                            dz4Var.J.V(null, null);
                            return;
                        default:
                            if (dz4Var.M.getAlpha() >= 0.25f) {
                                dz4Var.g(false);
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
        qq qqVar = this.k0;
        if (sz4.n != null) {
            oz4Var = sz4.n.d;
        } else {
            oz4Var = null;
        }
        qqVar.s(oz4Var, new gn4((byte) 23));
        if (rv6Var2 != null && rv6Var2 != p0) {
            rv6Var2 = this.k0.h(rv6Var2);
        }
        i();
        if (rv6Var2 != null && (rv6Var2 != p0 || this.f0.size() > 0)) {
            this.i0 = rv6Var2;
        } else {
            ArrayList arrayList3 = this.m0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                rv6Var2 = (rv6) this.m0.get(0);
                this.i0 = rv6Var2;
            } else {
                rv6Var2 = (rv6) this.k0.f;
                this.i0 = rv6Var2;
            }
        }
        this.j0 = b(rv6Var2);
        j();
        rv6 rv6Var3 = this.i0;
        if (rv6Var3 == ((rv6) this.k0.f)) {
            this.H.setText(fj6.M0(2131752162, null));
            return;
        }
        rv6 rv6Var4 = p0;
        TextView textView2 = this.H;
        if (rv6Var3 == rv6Var4) {
            textView2.setText(fj6.M0(2131744095, null));
        } else {
            textView2.setText(rv6Var3.c);
        }
    }

    public static void d(dz4 dz4Var, oz4 oz4Var) {
        qq qqVar = dz4Var.k0;
        ArrayList arrayList = dz4Var.n0;
        if (qqVar.s(oz4Var, new gn4((byte) 21))) {
            dz4Var.i();
            rv6 rv6Var = dz4Var.i0;
            if (rv6Var == null) {
                ArrayList arrayList2 = dz4Var.m0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    rv6Var = (rv6) dz4Var.m0.get(0);
                    dz4Var.i0 = rv6Var;
                } else {
                    rv6Var = (rv6) qqVar.f;
                    dz4Var.i0 = rv6Var;
                }
            } else if (rv6Var != p0) {
                rv6Var = qqVar.h(rv6Var);
                if (rv6Var == null) {
                    rv6Var = (rv6) qqVar.f;
                }
                dz4Var.i0 = rv6Var;
            }
            dz4Var.j0 = dz4Var.b(rv6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof bw6) && ((nk4) qqVar.a).a2((bw6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            dz4Var.j();
            xy4 xy4Var = dz4Var.f;
            if (xy4Var != null) {
                xy4Var.f();
            }
        }
    }

    public static Bitmap e(zy4 zy4Var) {
        Bitmap bitmap;
        if (zy4Var != null && (bitmap = zy4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.F(6.0f, bitmap);
        }
        return null;
    }

    public final List b(rv6 rv6Var) {
        if (rv6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = rv6Var.e;
        my4 my4Var = rv6Var.f;
        boolean z = this.P;
        int i = 0;
        if (my4Var != null) {
            if (!z) {
                return abstractList;
            }
            py4[] py4VarArr = my4Var.e;
            py4[] py4VarArr2 = new py4[py4VarArr.length];
            int length = py4VarArr.length;
            int i2 = 0;
            while (i < length) {
                py4 py4Var = py4VarArr[i];
                if (!py4Var.c) {
                    py4VarArr2[i2] = py4Var;
                    i2++;
                }
                i++;
            }
            nk4 nk4Var = (nk4) this.k0.a;
            if (i2 != py4VarArr.length) {
                py4VarArr = (py4[]) Arrays.copyOf(py4VarArr2, i2);
            }
            return new fz4(py4VarArr, nk4Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            bw6 bw6Var = (bw6) abstractList.get(i);
            if (!z || !bw6Var.b) {
                arrayList.add(bw6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.H5) {
            ArrayList arrayList = this.f0;
            arrayList.clear();
            if (!this.P) {
                ArrayList arrayList2 = mk7.w1(this.a).S1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    fib fibVar = (fib) obj;
                    if (!fibVar.g && !fibVar.w) {
                        arrayList.add(fibVar);
                    }
                }
            }
            i();
            j();
            xy4 xy4Var = this.f;
            if (xy4Var != null) {
                xy4Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= h50.d(32.0f, a.getCurrentActionBarHeight() + nm.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float e = this.W.e(z);
        float V1 = nm.V1(h, 0.0f, e);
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
        a6 a6Var = this.o0;
        if (a6Var != null) {
            a6Var.setAlpha(1.0f - e);
        }
        RectF rectF = nm.P;
        rectF.set(0.0f, V1, getWidth(), nm.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, nm.M(14.0f), nm.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, V1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(rv6 rv6Var, boolean z) {
        this.i0 = rv6Var;
        this.j0 = b(rv6Var);
        this.n0.clear();
        j();
        rv6 rv6Var2 = this.i0;
        rv6 rv6Var3 = (rv6) this.k0.f;
        TextView textView = this.H;
        if (rv6Var2 == rv6Var3) {
            textView.setText(fj6.M0(2131752162, null));
        } else if (rv6Var2 == p0) {
            textView.setText(fj6.M0(2131744095, null));
        } else {
            textView.setText(rv6Var2.c);
        }
        this.f.f();
        s32 s32Var = this.e;
        if (z) {
            zb6 zb6Var = new zb6(getContext(), 2);
            zb6Var.a = 1;
            zb6Var.p = nm.M(16.0f) + (-a.getCurrentActionBarHeight());
            s32Var.v0(zb6Var);
            return;
        }
        s32Var.g1(1, nm.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        zy4 zy4Var;
        if (this.e0 != null) {
            ArrayList arrayList = this.n0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.d0.a((bw6) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    ov ovVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        bw6 bw6Var = (bw6) obj;
                        if (bw6Var.b && !bw6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < ovVar.getChildCount()) {
                                    View childAt = ovVar.getChildAt(i2);
                                    if (childAt instanceof zy4) {
                                        zy4Var = (zy4) childAt;
                                        if (zy4Var.W == bw6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    zy4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(zy4Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.e0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        nm.a4(ovVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (nm.q.y * 0.35f);
    }

    public rv6 getSelectedAlbum() {
        return this.i0;
    }

    public String getTitle() {
        int i;
        if (this.P) {
            i = 2131754421;
        } else {
            i = 2131752044;
        }
        return fj6.M0(i, null);
    }

    public final int h() {
        int padding;
        ov ovVar = this.d;
        if (ovVar != null && ovVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < ovVar.getChildCount(); i2++) {
                View childAt = ovVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (ovVar == null) {
            return padding;
        }
        return nm.Y1(ovVar.getAlpha(), 0, padding);
    }

    public final void i() {
        td tdVar;
        w62 w62Var = this.J;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = w62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.k0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.m0 = arrayList2;
        Collections.sort(arrayList2, new ry4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.f0;
        boolean isEmpty = arrayList3.isEmpty();
        rv6 rv6Var = p0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.m0;
            arrayList4.add(!arrayList4.isEmpty(), rv6Var);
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
            rv6 rv6Var2 = (rv6) this.m0.get(i);
            y73 y73Var = this.b;
            if (rv6Var2 == rv6Var) {
                tdVar = new td(getContext(), rv6Var2.d, fj6.N0("StoryDraftsAlbum"), arrayList3.size(), y73Var);
            } else {
                List b = b(rv6Var2);
                if (!b.isEmpty()) {
                    tdVar = new td(getContext(), rv6Var2.d, rv6Var2.c, b.size(), y73Var);
                }
            }
            w62Var.getPopupLayout().addView(tdVar);
            tdVar.setOnClickListener(new vh3(this, rv6Var2, (byte) 19));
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
                M = -nm.n;
            } else {
                M = nm.M(8.0f);
            }
            nu8.u(scaleY.translationY(M), i63.h, 320L);
        }
        LinearLayout linearLayout = this.M;
        if (linearLayout != null) {
            w61 w61Var = this.N;
            if (w61Var != null) {
                w61Var.i(fj6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int M2 = nm.M(10.0f);
            int M3 = nm.M(10.0f);
            int M4 = nm.M(10.0f);
            if (nm.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(M2, M3, M4, nm.M(f6) + nm.n);
            if (this.a0 != z) {
                this.a0 = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = nm.M(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(i63.h).setDuration(320L).setListener(new wl4(this, z, (byte) 2)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        sz4 a = sz4.a();
        ArrayList arrayList = a.c;
        pz4 pz4Var = this.l0;
        if (!arrayList.contains(pz4Var)) {
            arrayList.add(pz4Var);
        }
        oz4 oz4Var = a.d;
        if (oz4Var != null) {
            d(this, oz4Var);
        }
        ex7.f(this.a).b(this, ex7.H5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sz4.a().c(this.l0);
        ex7.f(this.a).n(this, ex7.H5);
        zy4.i0.clear();
        zy4.j0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = zy4.g0;
            if (i < arrayList.size()) {
                ((ks3) arrayList.get(i)).cleanupQueue();
                ((ks3) arrayList.get(i)).recycle();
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
        int currentActionBarHeight = a.getCurrentActionBarHeight() + nm.m;
        ov ovVar = this.d;
        ovVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = nm.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + nm.m;
        int M3 = nm.M(1.0f);
        LinearLayout linearLayout = this.M;
        if (linearLayout == null) {
            M = 0;
        } else {
            if (nm.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            M = nm.M(i3 + 114);
        }
        ovVar.setPadding(M2, currentActionBarHeight2, M3, M + nm.n);
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setTranslationY(-nm.n);
        }
        if (linearLayout != null) {
            int M4 = nm.M(10.0f);
            int M5 = nm.M(10.0f);
            int M6 = nm.M(10.0f);
            if (nm.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(M4, M5, M6, nm.M(f2) + nm.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + nm.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = nm.n;
        int i4 = nm.m;
        int M7 = nm.M(10.0f);
        TextView textView = this.H;
        textView.setPadding(0, i4, M7, 0);
        if (!nm.S1()) {
            Point point = nm.q;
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
            nm.a4(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.c0 = runnable;
    }

    public void setOnSelectListener(nbf nbfVar) {
        this.d0 = nbfVar;
    }

    public void setOnSelectMultipleListener(pbf pbfVar) {
        this.e0 = pbfVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
