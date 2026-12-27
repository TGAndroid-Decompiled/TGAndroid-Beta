package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public abstract class ua1 extends FrameLayout implements hrd, ez7 {
    public static final int K = 0;
    public boolean H;
    public final jb I;
    public ja1 J;
    public final yf0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final epe d;
    public final e e;
    public final ArrayList f;
    public ba1 h;
    public final fpe n;
    public final sa1[] r;
    public ia1 s;
    public int w;
    public final k3b x;
    public int y;

    public ua1(Context context, e eVar, ea5 ea5Var, k3b k3bVar) {
        super(context);
        fpe ro9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        sa1[] sa1VarArr = new sa1[5];
        this.r = sa1VarArr;
        this.I = new jb(this, (byte) 1);
        this.e = eVar;
        this.x = k3bVar;
        if (k3bVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        sa1VarArr[0] = new sa1(qo6.M0(2131750719, null), 0, new ka1(this));
        sa1VarArr[1] = new sa1(qo6.M0(2131748290, null), 1, new pa1(this));
        sa1VarArr[2] = new sa1(qo6.M0(2131744970, null), 2, new ma1(this));
        sa1VarArr[3] = new sa1(qo6.M0(2131747953, null), 3, new ra1(this));
        int i = 0;
        while (true) {
            sa1[] sa1VarArr2 = this.r;
            if (i >= sa1VarArr2.length) {
                break;
            }
            sa1 sa1Var = sa1VarArr2[i];
            if (sa1Var != null) {
                this.f.add(i, sa1Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (k3bVar == null) {
            ro9Var = new fpe(getContext(), null);
        } else {
            ro9Var = new ro9(context, eVar.getResourceProvider(), k3bVar);
        }
        this.n = ro9Var;
        ro9Var.setAllowDisallowInterceptTouch(false);
        if (ea5Var != null) {
            ea5Var.c(ro9Var);
        }
        if (ea5Var == null && k3bVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(ro9Var, tzg.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        epe k = ro9Var.k(ea5Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, tzg.c(48.0f, -1));
        if (ea5Var != null) {
            frameLayout.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
        }
        addView(frameLayout, tzg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        ro9Var.setAdapter(new fa1(this, context, ea5Var, eVar, k3bVar));
        LinearLayout linearLayout = new LinearLayout(context);
        qsd.h(ord.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, tzg.c(48.0f, -1));
        an.Y3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        yf0 yf0Var = new yf0(true);
        this.a = yf0Var;
        imageView.setImageDrawable(yf0Var);
        int i2 = ord.s8;
        yf0Var.a(ord.v0(null, i2, false));
        int i3 = ord.t8;
        e4a d0 = ord.d0(ord.v0(null, i3, false), 1, -1);
        msd M = qsd.M(i3);
        imageView.setBackground(d0);
        qsd.j(imageView, d0, null, M, null);
        imageView.setContentDescription(qo6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(an.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ua1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ua1 ua1Var = this.b;
                switch (b) {
                    case 0:
                        ua1Var.J.l0();
                        return;
                    default:
                        ua1Var.J.clear();
                        return;
                }
            }
        });
        ip ipVar = new ip(context, true, true, true);
        ipVar.setTextSize(an.M(18.0f));
        ipVar.setTypeface(an.o());
        qsd.U(ipVar, i2, null);
        linearLayout.addView(ipVar, tzg.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(ipVar);
        t7 t7Var = new t7(context, null, ord.v0(null, i3, false), ord.v0(null, i2, false), false, null);
        t7Var.setIcon(2131232107);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            msd M2 = qsd.M(i3);
            t7Var.setBackground(background);
            qsd.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            qsd.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(qo6.M0(2131751521, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(an.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) {
            public final ua1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ua1 ua1Var = this.b;
                switch (b) {
                    case 0:
                        ua1Var.J.l0();
                        return;
                    default:
                        ua1Var.J.clear();
                        return;
                }
            }
        });
    }

    public final oo9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof ta1) {
            return ((ta1) view).a;
        }
        return (oo9) view;
    }

    public final void b(aa1 aa1Var, la1 la1Var) {
        boolean z;
        oo9 listView = getListView();
        if (la1Var.e == 2) {
            if (listView.getAdapter() instanceof ma1) {
                ma1 ma1Var = (ma1) listView.getAdapter();
                PhotoViewer s0 = PhotoViewer.s0();
                e eVar = this.e;
                s0.U1(null, eVar, null);
                ia1 ia1Var = this.s;
                if (ia1Var == null) {
                    ia1Var = new ia1(this);
                    this.s = ia1Var;
                }
                ia1Var.a = listView;
                File file = aa1Var.a;
                File file2 = aa1Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    an.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (aa1Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new t17(0, path, 0, z, 0, 0));
                    PhotoViewer.s0().p1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (la1Var.e == 3) {
            if (MediaController.x().H(aa1Var.f)) {
                if (!MediaController.x().G()) {
                    MediaController.x().P(aa1Var.f, true);
                    return;
                } else {
                    MediaController.x().Q(aa1Var.f);
                    return;
                }
            }
            MediaController.x().Q(aa1Var.f);
        }
    }

    public final void c(na1 na1Var, pa1 pa1Var, oo9 oo9Var) {
        ArrayList arrayList = pa1Var.e;
        PhotoViewer.s0().U1(null, this.e, null);
        ia1 ia1Var = this.s;
        if (ia1Var == null) {
            ia1Var = new ia1(this);
            this.s = ia1Var;
        }
        ia1Var.a = oo9Var;
        if (arrayList.indexOf(na1Var) >= 0) {
            PhotoViewer.s0().p1(pa1Var.r, arrayList.indexOf(na1Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua1.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            fpe fpeVar = this.n;
            if (i < fpeVar.getViewPages().length) {
                oo9 a = a(fpeVar.getViewPages()[i]);
                if (a != null) {
                    an.a4(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public oo9 getListView() {
        return a(this.n.getCurrentView());
    }

    public fpe getViewPager() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.I);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.I);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    public void setCacheModel(ba1 ba1Var) {
        this.h = ba1Var;
        d();
    }

    public void setDelegate(ja1 ja1Var) {
        this.J = ja1Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(ord.v0(null, ord.s8, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
