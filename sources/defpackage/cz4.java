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
public abstract class cz4 extends FrameLayout implements uv7 {
    public static final lu6 p0 = new lu6();
    public final TextView H;
    public final Drawable I;
    public final v62 J;
    public final r7 K;
    public final ImageView L;
    public final LinearLayout M;
    public final v61 N;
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
    public final x73 b;
    public boolean b0;
    public final Paint c;
    public Runnable c0;
    public final ov d;
    public w7f d0;
    public final r32 e;
    public y7f e0;
    public final wy4 f;
    public final ArrayList f0;
    public boolean g0;
    public final FrameLayout h;
    public boolean h0;
    public lu6 i0;
    public List j0;
    public final qq k0;
    public final oz4 l0;
    public ArrayList m0;
    public final kf9 n;
    public final ArrayList n0;
    public a6 o0;
    public final uy4 r;
    public final zab s;
    public final n46 w;
    public boolean x;
    public final a y;

    public cz4(int i, Context context, x73 x73Var, lu6 lu6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        nz4 nz4Var;
        lu6 lu6Var2 = lu6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.R = -2;
        this.W = new sn(this, 0L, 350L, h63.h);
        this.b0 = true;
        ArrayList arrayList = new ArrayList();
        this.f0 = arrayList;
        this.k0 = new qq((byte) 5);
        this.l0 = new oz4(new WeakReference(this), new fn4((byte) 23));
        this.n0 = new ArrayList();
        this.S = f;
        this.a = i;
        this.b = x73Var;
        this.P = z;
        this.Q = z2;
        this.T = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(nm.M(2.33f), 0.0f, nm.M(-0.4f), 134217728);
        ov ovVar = new ov(this, context, x73Var, (byte) 22);
        this.d = ovVar;
        ovVar.setItemSelectorColorProvider(new fn4((byte) 25));
        wy4 wy4Var = new wy4(this);
        this.f = wy4Var;
        ovVar.setAdapter(wy4Var);
        r32 r32Var = new r32(this);
        this.e = r32Var;
        ovVar.setLayoutManager(r32Var);
        ovVar.setFastScrollEnabled(1);
        ovVar.setFastScrollVisible(true);
        ovVar.getFastScroll().setAlpha(0.0f);
        r32Var.O = new ts0(this, (byte) 8);
        ovVar.i(new tj3((byte) 5));
        ovVar.setClipToPadding(false);
        addView(ovVar, nqh.e(-1, -1, 119));
        ovVar.setOnItemClickListener(new ye9(this) {
            public final cz4 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i2, View view) {
                w7f w7fVar;
                byte b = r2;
                Bitmap bitmap = null;
                cz4 cz4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = cz4Var.n0;
                        ArrayList arrayList3 = cz4Var.f0;
                        if (i2 >= 2 && cz4Var.d0 != null && (view instanceof yy4)) {
                            yy4 yy4Var = (yy4) view;
                            int i3 = i2 - 2;
                            if (cz4Var.g0) {
                                if (i3 == 0) {
                                    cz4Var.f(cz4.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (cz4Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    kgb kgbVar = (kgb) arrayList3.get(i3);
                                    w7f w7fVar2 = cz4Var.d0;
                                    if (kgbVar.K) {
                                        bitmap = cz4.e(yy4Var);
                                    }
                                    w7fVar2.a(kgbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < cz4Var.j0.size()) {
                                uu6 uu6Var = (uu6) cz4Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !cz4Var.U) {
                                    w7f w7fVar3 = cz4Var.d0;
                                    if (uu6Var.b && !uu6Var.d()) {
                                        bitmap = cz4.e(yy4Var);
                                    }
                                    w7fVar3.a(uu6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(uu6Var)) {
                                    arrayList2.remove(uu6Var);
                                } else if (arrayList2.size() + 1 > cz4Var.V) {
                                    int i4 = -cz4Var.R;
                                    cz4Var.R = i4;
                                    nm.F3(i4, yy4Var, null);
                                    oy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(uu6Var);
                                }
                                nm.a4(cz4Var.d);
                                cz4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        uy4 uy4Var = cz4Var.r;
                        r7 r7Var = cz4Var.K;
                        if (r7Var != null) {
                            nm.x1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < uy4Var.c.size() && (w7fVar = cz4Var.d0) != null) {
                            w7fVar.a(uy4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        ovVar.setOnItemLongClickListener(new tu3(this, (byte) 28));
        ovVar.setOnScrollListener(new ty4(this, (byte) 0));
        a aVar = new a(context, x73Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231249);
        aVar.L(436207615, false);
        aVar.M(-1, false);
        aVar.M(-1, true);
        addView(aVar, nqh.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new fi2(this, (byte) 19));
        r6 y = aVar.y();
        v62 v62Var = new v62(this, context, y, x73Var, (byte) 1);
        this.J = v62Var;
        v62Var.setSubMenuOpenSide(1);
        if (nm.S1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(v62Var, 0, nqh.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        v62Var.setOnClickListener(new View.OnClickListener(this) {
            public final cz4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                cz4 cz4Var = this.b;
                switch (b) {
                    case 0:
                        if (cz4Var.M.getAlpha() >= 0.25f) {
                            cz4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        cz4Var.g(false);
                        return;
                    case 2:
                        cz4Var.J.U(null, null);
                        return;
                    default:
                        if (cz4Var.M.getAlpha() >= 0.25f) {
                            cz4Var.g(false);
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
        v62Var.addView(textView, nqh.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, nqh.e(-1, -1, 119));
        kf9 kf9Var = new kf9(context, x73Var);
        this.n = kf9Var;
        float f3 = 10.0f;
        kf9Var.setLayoutManager(new nd5(3));
        uy4 uy4Var = new uy4(this);
        this.r = uy4Var;
        kf9Var.setAdapter(uy4Var);
        kf9Var.setOnScrollListener(new ty4(this, (byte) 1));
        kf9Var.setClipToPadding(true);
        kf9Var.i(new tj3((byte) 4));
        frameLayout.addView(kf9Var, nqh.e(-1, -1, 119));
        ln2 ln2Var = new ln2(context, x73Var, (byte) 1);
        ln2Var.setViewType(2);
        ln2Var.setAlpha(0.0f);
        ln2Var.setVisibility(8);
        frameLayout.addView(ln2Var, nqh.e(-1, -1, 119));
        zab zabVar = new zab(context, ln2Var, 11, x73Var);
        this.s = zabVar;
        zabVar.d.setTextSize(1, 16.0f);
        cke.X(zabVar.d, aje.s6, x73Var);
        zabVar.d.setTypeface(null);
        zabVar.d.setText(ki6.M0(2131745322, null));
        this.w = new n46(this, false, new en3(this, (byte) 10));
        frameLayout.addView(zabVar, nqh.e(-1, -1, 119));
        kf9Var.setEmptyView(zabVar);
        r7 a = y.a(0, 2131232517);
        a.N();
        a.L = new co0(this);
        this.K = a;
        a.setVisibility(8);
        a.setSearchFieldHint(ki6.M0(2131745323, null));
        kf9Var.setOnItemClickListener(new ye9(this) {
            public final cz4 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i2, View view) {
                w7f w7fVar;
                byte b = r2;
                Bitmap bitmap = null;
                cz4 cz4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = cz4Var.n0;
                        ArrayList arrayList3 = cz4Var.f0;
                        if (i2 >= 2 && cz4Var.d0 != null && (view instanceof yy4)) {
                            yy4 yy4Var = (yy4) view;
                            int i3 = i2 - 2;
                            if (cz4Var.g0) {
                                if (i3 == 0) {
                                    cz4Var.f(cz4.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (cz4Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    kgb kgbVar = (kgb) arrayList3.get(i3);
                                    w7f w7fVar2 = cz4Var.d0;
                                    if (kgbVar.K) {
                                        bitmap = cz4.e(yy4Var);
                                    }
                                    w7fVar2.a(kgbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < cz4Var.j0.size()) {
                                uu6 uu6Var = (uu6) cz4Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !cz4Var.U) {
                                    w7f w7fVar3 = cz4Var.d0;
                                    if (uu6Var.b && !uu6Var.d()) {
                                        bitmap = cz4.e(yy4Var);
                                    }
                                    w7fVar3.a(uu6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(uu6Var)) {
                                    arrayList2.remove(uu6Var);
                                } else if (arrayList2.size() + 1 > cz4Var.V) {
                                    int i4 = -cz4Var.R;
                                    cz4Var.R = i4;
                                    nm.F3(i4, yy4Var, null);
                                    oy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(uu6Var);
                                }
                                nm.a4(cz4Var.d);
                                cz4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        uy4 uy4Var2 = cz4Var.r;
                        r7 r7Var = cz4Var.K;
                        if (r7Var != null) {
                            nm.x1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < uy4Var2.c.size() && (w7fVar = cz4Var.d0) != null) {
                            w7fVar.a(uy4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = gj7.w1(i).S1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                kgb kgbVar = (kgb) obj;
                if (!kgbVar.g && !kgbVar.w) {
                    this.f0.add(kgbVar);
                }
            }
        }
        if (z2) {
            this.L = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.M = linearLayout;
            linearLayout.setOrientation(1);
            cke.h(aje.b5, x73Var, linearLayout);
            linearLayout.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(nm.n > 0 ? 0.0f : f3) + nm.n);
            addView(linearLayout, nqh.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(nm.M(32.0f));
            linearLayout.setVisibility(8);
            v61 v61Var = new v61(x73Var, context, true);
            v61Var.setRoundRadius(24);
            this.N = v61Var;
            v61Var.i(ki6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(v61Var, nqh.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                v61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final cz4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        cz4 cz4Var = this.b;
                        switch (b) {
                            case 0:
                                if (cz4Var.M.getAlpha() >= 0.25f) {
                                    cz4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                cz4Var.g(false);
                                return;
                            case 2:
                                cz4Var.J.U(null, null);
                                return;
                            default:
                                if (cz4Var.M.getAlpha() >= 0.25f) {
                                    cz4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            v61 v61Var2 = new v61(x73Var, context, z3);
            v61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            so2 so2Var = new so2(2131231954, 0);
            so2Var.r = -nm.M(1.33f);
            so2Var.s = nm.M(0.66f);
            spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.M0(2131744232, null));
            v61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(v61Var2, nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            v61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final cz4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cz4 cz4Var = this.b;
                    switch (b) {
                        case 0:
                            if (cz4Var.M.getAlpha() >= 0.25f) {
                                cz4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            cz4Var.g(false);
                            return;
                        case 2:
                            cz4Var.J.U(null, null);
                            return;
                        default:
                            if (cz4Var.M.getAlpha() >= 0.25f) {
                                cz4Var.g(false);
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
            int i3 = aje.xi;
            ShapeDrawable I = aje.I(M, aje.u0(i3, x73Var));
            yje M2 = cke.M(i3);
            imageView.setBackground(I);
            cke.j(imageView, I, M2, null, x73Var);
            cxh.b(imageView, 0.1f, 1.5f);
            addView(imageView, nqh.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final cz4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cz4 cz4Var = this.b;
                    switch (b) {
                        case 0:
                            if (cz4Var.M.getAlpha() >= 0.25f) {
                                cz4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            cz4Var.g(false);
                            return;
                        case 2:
                            cz4Var.J.U(null, null);
                            return;
                        default:
                            if (cz4Var.M.getAlpha() >= 0.25f) {
                                cz4Var.g(false);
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
        if (rz4.n != null) {
            nz4Var = rz4.n.d;
        } else {
            nz4Var = null;
        }
        qqVar.s(nz4Var, new fn4((byte) 24));
        if (lu6Var2 != null && lu6Var2 != p0) {
            lu6Var2 = this.k0.h(lu6Var2);
        }
        i();
        if (lu6Var2 != null && (lu6Var2 != p0 || this.f0.size() > 0)) {
            this.i0 = lu6Var2;
        } else {
            ArrayList arrayList3 = this.m0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                lu6Var2 = (lu6) this.m0.get(0);
                this.i0 = lu6Var2;
            } else {
                lu6Var2 = (lu6) this.k0.f;
                this.i0 = lu6Var2;
            }
        }
        this.j0 = b(lu6Var2);
        j();
        lu6 lu6Var3 = this.i0;
        if (lu6Var3 == ((lu6) this.k0.f)) {
            this.H.setText(ki6.M0(2131752162, null));
            return;
        }
        lu6 lu6Var4 = p0;
        TextView textView2 = this.H;
        if (lu6Var3 == lu6Var4) {
            textView2.setText(ki6.M0(2131744129, null));
        } else {
            textView2.setText(lu6Var3.c);
        }
    }

    public static void d(cz4 cz4Var, nz4 nz4Var) {
        qq qqVar = cz4Var.k0;
        ArrayList arrayList = cz4Var.n0;
        if (qqVar.s(nz4Var, new fn4((byte) 22))) {
            cz4Var.i();
            lu6 lu6Var = cz4Var.i0;
            if (lu6Var == null) {
                ArrayList arrayList2 = cz4Var.m0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    lu6Var = (lu6) cz4Var.m0.get(0);
                    cz4Var.i0 = lu6Var;
                } else {
                    lu6Var = (lu6) qqVar.f;
                    cz4Var.i0 = lu6Var;
                }
            } else if (lu6Var != p0) {
                lu6Var = qqVar.h(lu6Var);
                if (lu6Var == null) {
                    lu6Var = (lu6) qqVar.f;
                }
                cz4Var.i0 = lu6Var;
            }
            cz4Var.j0 = cz4Var.b(lu6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof uu6) && ((mk4) qqVar.a).a2((uu6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            cz4Var.j();
            wy4 wy4Var = cz4Var.f;
            if (wy4Var != null) {
                wy4Var.f();
            }
        }
    }

    public static Bitmap e(yy4 yy4Var) {
        Bitmap bitmap;
        if (yy4Var != null && (bitmap = yy4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.F(6.0f, bitmap);
        }
        return null;
    }

    public final List b(lu6 lu6Var) {
        if (lu6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = lu6Var.e;
        ly4 ly4Var = lu6Var.f;
        boolean z = this.P;
        int i = 0;
        if (ly4Var != null) {
            if (!z) {
                return abstractList;
            }
            oy4[] oy4VarArr = ly4Var.e;
            oy4[] oy4VarArr2 = new oy4[oy4VarArr.length];
            int length = oy4VarArr.length;
            int i2 = 0;
            while (i < length) {
                oy4 oy4Var = oy4VarArr[i];
                if (!oy4Var.c) {
                    oy4VarArr2[i2] = oy4Var;
                    i2++;
                }
                i++;
            }
            mk4 mk4Var = (mk4) this.k0.a;
            if (i2 != oy4VarArr.length) {
                oy4VarArr = (oy4[]) Arrays.copyOf(oy4VarArr2, i2);
            }
            return new ez4(oy4VarArr, mk4Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            uu6 uu6Var = (uu6) abstractList.get(i);
            if (!z || !uu6Var.b) {
                arrayList.add(uu6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.H5) {
            ArrayList arrayList = this.f0;
            arrayList.clear();
            if (!this.P) {
                ArrayList arrayList2 = gj7.w1(this.a).S1().w.b;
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
            wy4 wy4Var = this.f;
            if (wy4Var != null) {
                wy4Var.f();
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

    public final void f(lu6 lu6Var, boolean z) {
        this.i0 = lu6Var;
        this.j0 = b(lu6Var);
        this.n0.clear();
        j();
        lu6 lu6Var2 = this.i0;
        lu6 lu6Var3 = (lu6) this.k0.f;
        TextView textView = this.H;
        if (lu6Var2 == lu6Var3) {
            textView.setText(ki6.M0(2131752162, null));
        } else if (lu6Var2 == p0) {
            textView.setText(ki6.M0(2131744129, null));
        } else {
            textView.setText(lu6Var2.c);
        }
        this.f.f();
        r32 r32Var = this.e;
        if (z) {
            vb6 vb6Var = new vb6(getContext(), 2);
            vb6Var.a = 1;
            vb6Var.p = nm.M(16.0f) + (-a.getCurrentActionBarHeight());
            r32Var.v0(vb6Var);
            return;
        }
        r32Var.g1(1, nm.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        yy4 yy4Var;
        if (this.e0 != null) {
            ArrayList arrayList = this.n0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.d0.a((uu6) arrayList.get(0), null);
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
                        uu6 uu6Var = (uu6) obj;
                        if (uu6Var.b && !uu6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < ovVar.getChildCount()) {
                                    View childAt = ovVar.getChildAt(i2);
                                    if (childAt instanceof yy4) {
                                        yy4Var = (yy4) childAt;
                                        if (yy4Var.W == uu6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    yy4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(yy4Var);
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

    public lu6 getSelectedAlbum() {
        return this.i0;
    }

    public String getTitle() {
        int i;
        if (this.P) {
            i = 2131754421;
        } else {
            i = 2131752044;
        }
        return ki6.M0(i, null);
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
        v62 v62Var = this.J;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = v62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.k0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.m0 = arrayList2;
        Collections.sort(arrayList2, new qy4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.f0;
        boolean isEmpty = arrayList3.isEmpty();
        lu6 lu6Var = p0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.m0;
            arrayList4.add(!arrayList4.isEmpty(), lu6Var);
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
            lu6 lu6Var2 = (lu6) this.m0.get(i);
            x73 x73Var = this.b;
            if (lu6Var2 == lu6Var) {
                tdVar = new td(getContext(), lu6Var2.d, ki6.N0("StoryDraftsAlbum"), arrayList3.size(), x73Var);
            } else {
                List b = b(lu6Var2);
                if (!b.isEmpty()) {
                    tdVar = new td(getContext(), lu6Var2.d, lu6Var2.c, b.size(), x73Var);
                }
            }
            v62Var.getPopupLayout().addView(tdVar);
            tdVar.setOnClickListener(new uh3(this, lu6Var2, (byte) 19));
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
            vs8.u(scaleY.translationY(M), h63.h, 320L);
        }
        LinearLayout linearLayout = this.M;
        if (linearLayout != null) {
            v61 v61Var = this.N;
            if (v61Var != null) {
                v61Var.i(ki6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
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
                alpha2.translationY(f3).setInterpolator(h63.h).setDuration(320L).setListener(new vl4(this, z, (byte) 2)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        rz4 a = rz4.a();
        ArrayList arrayList = a.c;
        oz4 oz4Var = this.l0;
        if (!arrayList.contains(oz4Var)) {
            arrayList.add(oz4Var);
        }
        nz4 nz4Var = a.d;
        if (nz4Var != null) {
            d(this, nz4Var);
        }
        yv7.f(this.a).b(this, yv7.H5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rz4.a().c(this.l0);
        yv7.f(this.a).n(this, yv7.H5);
        yy4.i0.clear();
        yy4.j0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = yy4.g0;
            if (i < arrayList.size()) {
                ((js3) arrayList.get(i)).cleanupQueue();
                ((js3) arrayList.get(i)).recycle();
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

    public void setOnSelectListener(w7f w7fVar) {
        this.d0 = w7fVar;
    }

    public void setOnSelectMultipleListener(y7f y7fVar) {
        this.e0 = y7fVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
