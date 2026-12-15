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
public abstract class j91 extends FrameLayout implements oxb, nr7 {
    public static final int H = 0;
    public boolean E;
    public final jb F;
    public y81 G;
    public final pe0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final usc d;
    public final e e;
    public final ArrayList f;
    public p81 h;
    public final vsc n;
    public final h91[] r;
    public w81 s;
    public int w;
    public final eua x;
    public int y;

    public j91(Context context, e eVar, j45 j45Var, eua euaVar) {
        super(context);
        vsc dg9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        h91[] h91VarArr = new h91[5];
        this.r = h91VarArr;
        this.F = new jb(this, (byte) 1);
        this.e = eVar;
        this.x = euaVar;
        if (euaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        h91VarArr[0] = new h91(fi6.M0(2131750755, null), 0, new z81(this));
        h91VarArr[1] = new h91(fi6.M0(2131748369, null), 1, new e91(this));
        h91VarArr[2] = new h91(fi6.M0(2131745048, null), 2, new b91(this));
        h91VarArr[3] = new h91(fi6.M0(2131748030, null), 3, new g91(this));
        int i = 0;
        while (true) {
            h91[] h91VarArr2 = this.r;
            if (i >= h91VarArr2.length) {
                break;
            }
            h91 h91Var = h91VarArr2[i];
            if (h91Var != null) {
                this.f.add(i, h91Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (euaVar == null) {
            dg9Var = new vsc(getContext(), null);
        } else {
            dg9Var = new dg9(context, eVar.getResourceProvider(), euaVar);
        }
        this.n = dg9Var;
        dg9Var.setAllowDisallowInterceptTouch(false);
        if (j45Var != null) {
            j45Var.c(dg9Var);
        }
        if (j45Var == null && euaVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(dg9Var, x2f.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        usc l = dg9Var.l(j45Var != null ? -2 : 3, true);
        this.d = l;
        frameLayout.addView(l, x2f.c(48.0f, -1));
        if (j45Var != null) {
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
        }
        addView(frameLayout, x2f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        dg9Var.setAdapter(new t81(this, context, j45Var, eVar, euaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        xyb.h(vxb.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, x2f.c(48.0f, -1));
        bm.W3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        pe0 pe0Var = new pe0(true);
        this.a = pe0Var;
        imageView.setImageDrawable(pe0Var);
        int i2 = vxb.s8;
        pe0Var.a(vxb.v0(null, i2, false));
        int i3 = vxb.t8;
        tv9 c0 = vxb.c0(vxb.v0(null, i3, false), 1, -1);
        tyb M = xyb.M(i3);
        imageView.setBackground(c0);
        xyb.j(imageView, c0, null, M, null);
        imageView.setContentDescription(fi6.M0(2131752000, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final j91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j91 j91Var = this.b;
                switch (b) {
                    case 0:
                        j91Var.G.y();
                        return;
                    default:
                        j91Var.G.clear();
                        return;
                }
            }
        });
        jo joVar = new jo(context, true, true, true);
        joVar.setTextSize(bm.M(18.0f));
        joVar.setTypeface(bm.o());
        xyb.U(joVar, i2, null);
        linearLayout.addView(joVar, x2f.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(joVar);
        t7 t7Var = new t7(context, null, vxb.v0(null, i3, false), vxb.v0(null, i2, false), false, null);
        t7Var.setIcon(2131232102);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            tyb M2 = xyb.M(i3);
            t7Var.setBackground(background);
            xyb.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            xyb.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(fi6.M0(2131751557, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(bm.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) {
            public final j91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                j91 j91Var = this.b;
                switch (b) {
                    case 0:
                        j91Var.G.y();
                        return;
                    default:
                        j91Var.G.clear();
                        return;
                }
            }
        });
    }

    public final ag9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof i91) {
            return ((i91) view).a;
        }
        return (ag9) view;
    }

    public final void b(o81 o81Var, a91 a91Var) {
        boolean z;
        ag9 listView = getListView();
        if (a91Var.e == 2) {
            if (listView.getAdapter() instanceof b91) {
                b91 b91Var = (b91) listView.getAdapter();
                PhotoViewer r0 = PhotoViewer.r0();
                e eVar = this.e;
                r0.T1(null, eVar, null);
                w81 w81Var = this.s;
                if (w81Var == null) {
                    w81Var = new w81(this);
                    this.s = w81Var;
                }
                w81Var.a = listView;
                File file = o81Var.a;
                File file2 = o81Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    bm.v2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (o81Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new qu6(0, path, 0, z, 0, 0));
                    PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (a91Var.e == 3) {
            if (MediaController.y().H(o81Var.f)) {
                if (!MediaController.y().G()) {
                    MediaController.y().P(o81Var.f, true);
                    return;
                } else {
                    MediaController.y().Q(o81Var.f);
                    return;
                }
            }
            MediaController.y().Q(o81Var.f);
        }
    }

    public final void c(c91 c91Var, e91 e91Var, ag9 ag9Var) {
        ArrayList arrayList = e91Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        w81 w81Var = this.s;
        if (w81Var == null) {
            w81Var = new w81(this);
            this.s = w81Var;
        }
        w81Var.a = ag9Var;
        if (arrayList.indexOf(c91Var) >= 0) {
            PhotoViewer.r0().o1(e91Var.r, arrayList.indexOf(c91Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j91.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            vsc vscVar = this.n;
            if (i < vscVar.getViewPages().length) {
                ag9 a = a(vscVar.getViewPages()[i]);
                if (a != null) {
                    bm.Y3(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public ag9 getListView() {
        return a(this.n.getCurrentView());
    }

    public vsc getViewPager() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.F);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.F);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    public void setCacheModel(p81 p81Var) {
        this.h = p81Var;
        d();
    }

    public void setDelegate(y81 y81Var) {
        this.G = y81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(vxb.v0(null, vxb.s8, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
