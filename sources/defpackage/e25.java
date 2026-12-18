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
public abstract class e25 extends FrameLayout implements r18 {
    public static final f07 p0 = new f07();
    public final TextView H;
    public final Drawable I;
    public final f82 J;
    public final t7 K;
    public final ImageView L;
    public final LinearLayout M;
    public final f71 N;
    public boolean O;
    public final boolean P;
    public final boolean Q;
    public int R;
    public final float S;
    public final boolean T;
    public boolean U;
    public int V;
    public final hn W;
    public final int a;
    public boolean a0;
    public final y93 b;
    public boolean b0;
    public final Paint c;
    public Runnable c0;
    public final ev d;
    public rvc d0;
    public final z42 e;
    public tvc e0;
    public final y15 f;
    public final ArrayList f0;
    public boolean g0;
    public final FrameLayout h;
    public boolean h0;
    public f07 i0;
    public List j0;
    public final fq k0;
    public final q25 l0;
    public ArrayList m0;
    public final bn9 n;
    public final ArrayList n0;
    public b6 o0;
    public final w15 r;
    public final rkb s;
    public final k96 w;
    public boolean x;
    public final a y;

    public e25(int i, Context context, y93 y93Var, f07 f07Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        p25 p25Var;
        f07 f07Var2 = f07Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.R = -2;
        this.W = new hn(this, 0L, 350L, i83.h);
        this.b0 = true;
        ArrayList arrayList = new ArrayList();
        this.f0 = arrayList;
        this.k0 = new fq((byte) 4);
        this.l0 = new q25(new WeakReference(this), new cq4((byte) 22));
        this.n0 = new ArrayList();
        this.S = f;
        this.a = i;
        this.b = y93Var;
        this.P = z;
        this.Q = z2;
        this.T = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(cm.M(2.33f), 0.0f, cm.M(-0.4f), 134217728);
        ev evVar = new ev(this, context, y93Var, (byte) 22);
        this.d = evVar;
        evVar.setItemSelectorColorProvider(new cq4((byte) 24));
        y15 y15Var = new y15(this);
        this.f = y15Var;
        evVar.setAdapter(y15Var);
        z42 z42Var = new z42(this);
        this.e = z42Var;
        evVar.setLayoutManager(z42Var);
        evVar.setFastScrollEnabled(1);
        evVar.setFastScrollVisible(true);
        evVar.getFastScroll().setAlpha(0.0f);
        z42Var.O = new ws0(this, (byte) 7);
        evVar.i(new bt1((byte) 6));
        evVar.setClipToPadding(false);
        addView(evVar, zdf.e(-1, -1, 119));
        evVar.setOnItemClickListener(new pm9(this) {
            public final e25 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                rvc rvcVar;
                byte b = r2;
                Bitmap bitmap = null;
                e25 e25Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = e25Var.n0;
                        ArrayList arrayList3 = e25Var.f0;
                        if (i2 >= 2 && e25Var.d0 != null && (view instanceof a25)) {
                            a25 a25Var = (a25) view;
                            int i3 = i2 - 2;
                            if (e25Var.g0) {
                                if (i3 == 0) {
                                    e25Var.f(e25.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (e25Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    aqb aqbVar = (aqb) arrayList3.get(i3);
                                    rvc rvcVar2 = e25Var.d0;
                                    if (aqbVar.K) {
                                        bitmap = e25.e(a25Var);
                                    }
                                    rvcVar2.a(aqbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < e25Var.j0.size()) {
                                p07 p07Var = (p07) e25Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !e25Var.U) {
                                    rvc rvcVar3 = e25Var.d0;
                                    if (p07Var.b && !p07Var.d()) {
                                        bitmap = e25.e(a25Var);
                                    }
                                    rvcVar3.a(p07Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(p07Var)) {
                                    arrayList2.remove(p07Var);
                                } else if (arrayList2.size() + 1 > e25Var.V) {
                                    int i4 = -e25Var.R;
                                    e25Var.R = i4;
                                    cm.D3(i4, a25Var, null);
                                    uy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(p07Var);
                                }
                                cm.Y3(e25Var.d);
                                e25Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        w15 w15Var = e25Var.r;
                        t7 t7Var = e25Var.K;
                        if (t7Var != null) {
                            cm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < w15Var.c.size() && (rvcVar = e25Var.d0) != null) {
                            rvcVar.a(w15Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        evVar.setOnItemLongClickListener(new b04(this, (byte) 25));
        evVar.setOnScrollListener(new v15(this, (byte) 0));
        a aVar = new a(context, y93Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231248);
        aVar.I(436207615, false);
        aVar.J(-1, false);
        aVar.J(-1, true);
        addView(aVar, zdf.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new xj2(this, (byte) 19));
        s6 w = aVar.w();
        f82 f82Var = new f82(this, context, w, y93Var, (byte) 1);
        this.J = f82Var;
        f82Var.setSubMenuOpenSide(1);
        if (cm.R1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(f82Var, 0, zdf.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        f82Var.setOnClickListener(new View.OnClickListener(this) {
            public final e25 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                e25 e25Var = this.b;
                switch (b) {
                    case 0:
                        if (e25Var.M.getAlpha() >= 0.25f) {
                            e25Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        e25Var.g(false);
                        return;
                    case 2:
                        e25Var.J.U(null, null);
                        return;
                    default:
                        if (e25Var.M.getAlpha() >= 0.25f) {
                            e25Var.g(false);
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
        textView.setTypeface(cm.o());
        Drawable mutate = context.getResources().getDrawable(2131231261).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(cm.M(4.0f));
        textView.setPadding(0, cm.m, cm.M(10.0f), 0);
        f82Var.addView(textView, zdf.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, zdf.e(-1, -1, 119));
        bn9 bn9Var = new bn9(context, y93Var);
        this.n = bn9Var;
        float f3 = 10.0f;
        bn9Var.setLayoutManager(new tg5(3));
        w15 w15Var = new w15(this);
        this.r = w15Var;
        bn9Var.setAdapter(w15Var);
        bn9Var.setOnScrollListener(new v15(this, (byte) 1));
        bn9Var.setClipToPadding(true);
        bn9Var.i(new bt1((byte) 5));
        frameLayout.addView(bn9Var, zdf.e(-1, -1, 119));
        gp2 gp2Var = new gp2(context, y93Var, (byte) 1);
        gp2Var.setViewType(2);
        gp2Var.setAlpha(0.0f);
        gp2Var.setVisibility(8);
        frameLayout.addView(gp2Var, zdf.e(-1, -1, 119));
        rkb rkbVar = new rkb(context, gp2Var, 11, y93Var);
        this.s = rkbVar;
        rkbVar.d.setTextSize(1, 16.0f);
        m7c.X(rkbVar.d, j6c.s6, y93Var);
        rkbVar.d.setTypeface(null);
        rkbVar.d.setText(on6.M0(2131745364, null));
        this.w = new k96(this, false, new gp3(this, (byte) 10));
        frameLayout.addView(rkbVar, zdf.e(-1, -1, 119));
        bn9Var.setEmptyView(rkbVar);
        t7 a = w.a(0, 2131232516);
        a.N();
        a.L = new co0(this);
        this.K = a;
        a.setVisibility(8);
        a.setSearchFieldHint(on6.M0(2131745365, null));
        bn9Var.setOnItemClickListener(new pm9(this) {
            public final e25 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                rvc rvcVar;
                byte b = r2;
                Bitmap bitmap = null;
                e25 e25Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = e25Var.n0;
                        ArrayList arrayList3 = e25Var.f0;
                        if (i2 >= 2 && e25Var.d0 != null && (view instanceof a25)) {
                            a25 a25Var = (a25) view;
                            int i3 = i2 - 2;
                            if (e25Var.g0) {
                                if (i3 == 0) {
                                    e25Var.f(e25.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (e25Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    aqb aqbVar = (aqb) arrayList3.get(i3);
                                    rvc rvcVar2 = e25Var.d0;
                                    if (aqbVar.K) {
                                        bitmap = e25.e(a25Var);
                                    }
                                    rvcVar2.a(aqbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < e25Var.j0.size()) {
                                p07 p07Var = (p07) e25Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !e25Var.U) {
                                    rvc rvcVar3 = e25Var.d0;
                                    if (p07Var.b && !p07Var.d()) {
                                        bitmap = e25.e(a25Var);
                                    }
                                    rvcVar3.a(p07Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(p07Var)) {
                                    arrayList2.remove(p07Var);
                                } else if (arrayList2.size() + 1 > e25Var.V) {
                                    int i4 = -e25Var.R;
                                    e25Var.R = i4;
                                    cm.D3(i4, a25Var, null);
                                    uy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(p07Var);
                                }
                                cm.Y3(e25Var.d);
                                e25Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        w15 w15Var2 = e25Var.r;
                        t7 t7Var = e25Var.K;
                        if (t7Var != null) {
                            cm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < w15Var2.c.size() && (rvcVar = e25Var.d0) != null) {
                            rvcVar.a(w15Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = ep7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                aqb aqbVar = (aqb) obj;
                if (!aqbVar.g && !aqbVar.w) {
                    this.f0.add(aqbVar);
                }
            }
        }
        if (z2) {
            this.L = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.M = linearLayout;
            linearLayout.setOrientation(1);
            m7c.h(j6c.b5, y93Var, linearLayout);
            linearLayout.setPadding(cm.M(10.0f), cm.M(10.0f), cm.M(10.0f), cm.M(cm.n > 0 ? 0.0f : f3) + cm.n);
            addView(linearLayout, zdf.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(cm.M(32.0f));
            linearLayout.setVisibility(8);
            f71 f71Var = new f71(y93Var, context, true);
            f71Var.setRoundRadius(24);
            this.N = f71Var;
            f71Var.i(on6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(f71Var, zdf.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                f71Var.setOnClickListener(new View.OnClickListener(this) {
                    public final e25 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        e25 e25Var = this.b;
                        switch (b) {
                            case 0:
                                if (e25Var.M.getAlpha() >= 0.25f) {
                                    e25Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                e25Var.g(false);
                                return;
                            case 2:
                                e25Var.J.U(null, null);
                                return;
                            default:
                                if (e25Var.M.getAlpha() >= 0.25f) {
                                    e25Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            f71 f71Var2 = new f71(y93Var, context, z3);
            f71Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            mq2 mq2Var = new mq2(2131231953, 0);
            mq2Var.r = -cm.M(1.33f);
            mq2Var.s = cm.M(0.66f);
            spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) on6.M0(2131744303, null));
            f71Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(f71Var2, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            f71Var2.setOnClickListener(new View.OnClickListener(this) {
                public final e25 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    e25 e25Var = this.b;
                    switch (b) {
                        case 0:
                            if (e25Var.M.getAlpha() >= 0.25f) {
                                e25Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            e25Var.g(false);
                            return;
                        case 2:
                            e25Var.J.U(null, null);
                            return;
                        default:
                            if (e25Var.M.getAlpha() >= 0.25f) {
                                e25Var.g(false);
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
            imageView.setImageResource(2131231203);
            int M = cm.M(56.0f);
            int i3 = j6c.xi;
            ShapeDrawable H = j6c.H(M, j6c.u0(i3, y93Var));
            i7c M2 = m7c.M(i3);
            imageView.setBackground(H);
            m7c.j(imageView, H, M2, null, y93Var);
            nkf.b(imageView, 0.1f, 1.5f);
            addView(imageView, zdf.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final e25 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    e25 e25Var = this.b;
                    switch (b) {
                        case 0:
                            if (e25Var.M.getAlpha() >= 0.25f) {
                                e25Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            e25Var.g(false);
                            return;
                        case 2:
                            e25Var.J.U(null, null);
                            return;
                        default:
                            if (e25Var.M.getAlpha() >= 0.25f) {
                                e25Var.g(false);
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
        fq fqVar = this.k0;
        if (t25.n != null) {
            p25Var = t25.n.d;
        } else {
            p25Var = null;
        }
        fqVar.q(p25Var, new cq4((byte) 23));
        if (f07Var2 != null && f07Var2 != p0) {
            f07Var2 = this.k0.f(f07Var2);
        }
        i();
        if (f07Var2 != null && (f07Var2 != p0 || this.f0.size() > 0)) {
            this.i0 = f07Var2;
        } else {
            ArrayList arrayList3 = this.m0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                f07Var2 = (f07) this.m0.get(0);
                this.i0 = f07Var2;
            } else {
                f07Var2 = (f07) this.k0.f;
                this.i0 = f07Var2;
            }
        }
        this.j0 = b(f07Var2);
        j();
        f07 f07Var3 = this.i0;
        if (f07Var3 == ((f07) this.k0.f)) {
            this.H.setText(on6.M0(2131752197, null));
            return;
        }
        f07 f07Var4 = p0;
        TextView textView2 = this.H;
        if (f07Var3 == f07Var4) {
            textView2.setText(on6.M0(2131744200, null));
        } else {
            textView2.setText(f07Var3.c);
        }
    }

    public static void d(e25 e25Var, p25 p25Var) {
        fq fqVar = e25Var.k0;
        ArrayList arrayList = e25Var.n0;
        if (fqVar.q(p25Var, new cq4((byte) 21))) {
            e25Var.i();
            f07 f07Var = e25Var.i0;
            if (f07Var == null) {
                ArrayList arrayList2 = e25Var.m0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    f07Var = (f07) e25Var.m0.get(0);
                    e25Var.i0 = f07Var;
                } else {
                    f07Var = (f07) fqVar.f;
                    e25Var.i0 = f07Var;
                }
            } else if (f07Var != p0) {
                f07Var = fqVar.f(f07Var);
                if (f07Var == null) {
                    f07Var = (f07) fqVar.f;
                }
                e25Var.i0 = f07Var;
            }
            e25Var.j0 = e25Var.b(f07Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof p07) && ((br4) fqVar.a).C((p07) obj) == null) {
                    arrayList.remove(size);
                }
            }
            e25Var.j();
            y15 y15Var = e25Var.f;
            if (y15Var != null) {
                y15Var.f();
            }
        }
    }

    public static Bitmap e(a25 a25Var) {
        Bitmap bitmap;
        if (a25Var != null && (bitmap = a25Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(f07 f07Var) {
        if (f07Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = f07Var.e;
        n15 n15Var = f07Var.f;
        boolean z = this.P;
        int i = 0;
        if (n15Var != null) {
            if (!z) {
                return abstractList;
            }
            q15[] q15VarArr = n15Var.e;
            q15[] q15VarArr2 = new q15[q15VarArr.length];
            int length = q15VarArr.length;
            int i2 = 0;
            while (i < length) {
                q15 q15Var = q15VarArr[i];
                if (!q15Var.c) {
                    q15VarArr2[i2] = q15Var;
                    i2++;
                }
                i++;
            }
            br4 br4Var = (br4) this.k0.a;
            if (i2 != q15VarArr.length) {
                q15VarArr = (q15[]) Arrays.copyOf(q15VarArr2, i2);
            }
            return new g25(q15VarArr, br4Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            p07 p07Var = (p07) abstractList.get(i);
            if (!z || !p07Var.b) {
                arrayList.add(p07Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.D5) {
            ArrayList arrayList = this.f0;
            arrayList.clear();
            if (!this.P) {
                ArrayList arrayList2 = ep7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    aqb aqbVar = (aqb) obj;
                    if (!aqbVar.g && !aqbVar.w) {
                        arrayList.add(aqbVar);
                    }
                }
            }
            i();
            j();
            y15 y15Var = this.f;
            if (y15Var != null) {
                y15Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= y40.d(32.0f, a.getCurrentActionBarHeight() + cm.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float d = this.W.d(z);
        float U1 = cm.U1(h, 0.0f, d);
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
        b6 b6Var = this.o0;
        if (b6Var != null) {
            b6Var.setAlpha(1.0f - d);
        }
        RectF rectF = cm.P;
        rectF.set(0.0f, U1, getWidth(), cm.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, cm.M(14.0f), cm.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, U1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(f07 f07Var, boolean z) {
        this.i0 = f07Var;
        this.j0 = b(f07Var);
        this.n0.clear();
        j();
        f07 f07Var2 = this.i0;
        f07 f07Var3 = (f07) this.k0.f;
        TextView textView = this.H;
        if (f07Var2 == f07Var3) {
            textView.setText(on6.M0(2131752197, null));
        } else if (f07Var2 == p0) {
            textView.setText(on6.M0(2131744200, null));
        } else {
            textView.setText(f07Var2.c);
        }
        this.f.f();
        z42 z42Var = this.e;
        if (z) {
            wg6 wg6Var = new wg6(getContext(), 2);
            wg6Var.a = 1;
            wg6Var.p = cm.M(16.0f) + (-a.getCurrentActionBarHeight());
            z42Var.v0(wg6Var);
            return;
        }
        z42Var.g1(1, cm.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        a25 a25Var;
        if (this.e0 != null) {
            ArrayList arrayList = this.n0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.d0.a((p07) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    ev evVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        p07 p07Var = (p07) obj;
                        if (p07Var.b && !p07Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < evVar.getChildCount()) {
                                    View childAt = evVar.getChildAt(i2);
                                    if (childAt instanceof a25) {
                                        a25Var = (a25) childAt;
                                        if (a25Var.W == p07Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    a25Var = null;
                                    break;
                                }
                            }
                            bitmap = e(a25Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.e0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        cm.Y3(evVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (cm.q.y * 0.35f);
    }

    public f07 getSelectedAlbum() {
        return this.i0;
    }

    public String getTitle() {
        int i;
        if (this.P) {
            i = 2131754421;
        } else {
            i = 2131752080;
        }
        return on6.M0(i, null);
    }

    public final int h() {
        int padding;
        ev evVar = this.d;
        if (evVar != null && evVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < evVar.getChildCount(); i2++) {
                View childAt = evVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (evVar == null) {
            return padding;
        }
        return cm.X1(evVar.getAlpha(), 0, padding);
    }

    public final void i() {
        wc wcVar;
        f82 f82Var = this.J;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = f82Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.k0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.m0 = arrayList2;
        Collections.sort(arrayList2, new s15(arrayList, (byte) 0));
        ArrayList arrayList3 = this.f0;
        boolean isEmpty = arrayList3.isEmpty();
        f07 f07Var = p0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.m0;
            arrayList4.add(!arrayList4.isEmpty(), f07Var);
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
            f07 f07Var2 = (f07) this.m0.get(i);
            y93 y93Var = this.b;
            if (f07Var2 == f07Var) {
                wcVar = new wc(getContext(), f07Var2.d, on6.N0("StoryDraftsAlbum"), arrayList3.size(), y93Var);
            } else {
                List b = b(f07Var2);
                if (!b.isEmpty()) {
                    wcVar = new wc(getContext(), f07Var2.d, f07Var2.c, b.size(), y93Var);
                }
            }
            f82Var.getPopupLayout().addView(wcVar);
            wcVar.setOnClickListener(new tj3(this, f07Var2, (byte) 19));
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
                M = -cm.n;
            } else {
                M = cm.M(8.0f);
            }
            wz8.u(scaleY.translationY(M), i83.h, 320L);
        }
        LinearLayout linearLayout = this.M;
        if (linearLayout != null) {
            f71 f71Var = this.N;
            if (f71Var != null) {
                f71Var.i(on6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int M2 = cm.M(10.0f);
            int M3 = cm.M(10.0f);
            int M4 = cm.M(10.0f);
            if (cm.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(M2, M3, M4, cm.M(f6) + cm.n);
            if (this.a0 != z) {
                this.a0 = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = cm.M(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(i83.h).setDuration(320L).setListener(new ro4((byte) 2, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        t25 a = t25.a();
        ArrayList arrayList = a.c;
        q25 q25Var = this.l0;
        if (!arrayList.contains(q25Var)) {
            arrayList.add(q25Var);
        }
        p25 p25Var = a.d;
        if (p25Var != null) {
            d(this, p25Var);
        }
        v18.f(this.a).b(this, v18.D5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t25.a().c(this.l0);
        v18.f(this.a).n(this, v18.D5);
        a25.i0.clear();
        a25.j0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = a25.g0;
            if (i < arrayList.size()) {
                ((ju3) arrayList.get(i)).cleanupQueue();
                ((ju3) arrayList.get(i)).recycle();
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
        int currentActionBarHeight = a.getCurrentActionBarHeight() + cm.m;
        ev evVar = this.d;
        evVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = cm.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + cm.m;
        int M3 = cm.M(1.0f);
        LinearLayout linearLayout = this.M;
        if (linearLayout == null) {
            M = 0;
        } else {
            if (cm.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            M = cm.M(i3 + 114);
        }
        evVar.setPadding(M2, currentActionBarHeight2, M3, M + cm.n);
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setTranslationY(-cm.n);
        }
        if (linearLayout != null) {
            int M4 = cm.M(10.0f);
            int M5 = cm.M(10.0f);
            int M6 = cm.M(10.0f);
            if (cm.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(M4, M5, M6, cm.M(f2) + cm.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + cm.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = cm.n;
        int i4 = cm.m;
        int M7 = cm.M(10.0f);
        TextView textView = this.H;
        textView.setPadding(0, i4, M7, 0);
        if (!cm.R1()) {
            Point point = cm.q;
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
            cm.Y3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.c0 = runnable;
    }

    public void setOnSelectListener(rvc rvcVar) {
        this.d0 = rvcVar;
    }

    public void setOnSelectMultipleListener(tvc tvcVar) {
        this.e0 = tvcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
