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
public abstract class a91 extends FrameLayout implements kvb, wp7 {
    public static final int H = 0;
    public boolean E;
    public final ib F;
    public p81 G;
    public final je0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final sqc d;
    public final e e;
    public final ArrayList f;
    public h81 h;
    public final tqc n;
    public final y81[] r;
    public o81 s;
    public int w;
    public final gsa x;
    public int y;

    public a91(Context context, e eVar, t25 t25Var, gsa gsaVar) {
        super(context);
        tqc fe9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        y81[] y81VarArr = new y81[5];
        this.r = y81VarArr;
        this.F = new ib(this, (byte) 1);
        this.e = eVar;
        this.x = gsaVar;
        if (gsaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        y81VarArr[0] = new y81(fg6.M0(2131750754, null), 0, new q81(this));
        y81VarArr[1] = new y81(fg6.M0(2131748395, null), 1, new v81(this));
        y81VarArr[2] = new y81(fg6.M0(2131745087, null), 2, new s81(this));
        y81VarArr[3] = new y81(fg6.M0(2131748063, null), 3, new x81(this));
        int i = 0;
        while (true) {
            y81[] y81VarArr2 = this.r;
            if (i >= y81VarArr2.length) {
                break;
            }
            y81 y81Var = y81VarArr2[i];
            if (y81Var != null) {
                this.f.add(i, y81Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (gsaVar == null) {
            fe9Var = new tqc(getContext(), null);
        } else {
            fe9Var = new fe9(context, eVar.getResourceProvider(), gsaVar);
        }
        this.n = fe9Var;
        fe9Var.setAllowDisallowInterceptTouch(false);
        if (t25Var != null) {
            t25Var.c(fe9Var);
        }
        if (t25Var == null && gsaVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(fe9Var, n0f.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        sqc k = fe9Var.k(t25Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, n0f.c(48.0f, -1));
        if (t25Var != null) {
            frameLayout.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        }
        addView(frameLayout, n0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        fe9Var.setAdapter(new l81(this, context, t25Var, eVar, gsaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        qwb.h(svb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, n0f.c(48.0f, -1));
        ul.V3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        je0 je0Var = new je0(true);
        this.a = je0Var;
        imageView.setImageDrawable(je0Var);
        int i2 = svb.y8;
        je0Var.a(svb.x0(null, i2, false));
        int i3 = svb.z8;
        kg0 f0 = svb.f0(svb.x0(null, i3, false), 1, -1);
        mwb M = qwb.M(i3);
        imageView.setBackground(f0);
        qwb.j(imageView, f0, null, M, null);
        imageView.setContentDescription(fg6.M0(2131751999, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(ul.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final a91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a91 a91Var = this.b;
                switch (b) {
                    case 0:
                        a91Var.G.s();
                        return;
                    default:
                        a91Var.G.clear();
                        return;
                }
            }
        });
        ao aoVar = new ao(context, true, true, true);
        aoVar.setTextSize(ul.M(18.0f));
        aoVar.setTypeface(ul.o());
        qwb.U(aoVar, i2, null);
        linearLayout.addView(aoVar, n0f.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(aoVar);
        t7 t7Var = new t7(context, null, svb.x0(null, i3, false), svb.x0(null, i2, false), false, null);
        t7Var.setIcon(2131232100);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            mwb M2 = qwb.M(i3);
            t7Var.setBackground(background);
            qwb.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            qwb.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(fg6.M0(2131751556, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(ul.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) {
            public final a91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                a91 a91Var = this.b;
                switch (b) {
                    case 0:
                        a91Var.G.s();
                        return;
                    default:
                        a91Var.G.clear();
                        return;
                }
            }
        });
    }

    public final ce9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof z81) {
            return ((z81) view).a;
        }
        return (ce9) view;
    }

    public final void b(g81 g81Var, r81 r81Var) {
        boolean z;
        ce9 listView = getListView();
        if (r81Var.e == 2) {
            if (listView.getAdapter() instanceof s81) {
                s81 s81Var = (s81) listView.getAdapter();
                PhotoViewer r0 = PhotoViewer.r0();
                e eVar = this.e;
                r0.T1(null, eVar, null);
                o81 o81Var = this.s;
                if (o81Var == null) {
                    o81Var = new o81(this);
                    this.s = o81Var;
                }
                o81Var.a = listView;
                File file = g81Var.a;
                File file2 = g81Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    ul.u2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (g81Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new ct6(0, path, 0, z, 0, 0));
                    PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (r81Var.e == 3) {
            if (MediaController.z().H(g81Var.f)) {
                if (!MediaController.z().G()) {
                    MediaController.z().U(g81Var.f, true);
                    return;
                } else {
                    MediaController.z().V(g81Var.f);
                    return;
                }
            }
            MediaController.z().V(g81Var.f);
        }
    }

    public final void c(t81 t81Var, v81 v81Var, ce9 ce9Var) {
        ArrayList arrayList = v81Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        o81 o81Var = this.s;
        if (o81Var == null) {
            o81Var = new o81(this);
            this.s = o81Var;
        }
        o81Var.a = ce9Var;
        if (arrayList.indexOf(t81Var) >= 0) {
            PhotoViewer.r0().o1(v81Var.r, arrayList.indexOf(t81Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a91.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            tqc tqcVar = this.n;
            if (i < tqcVar.getViewPages().length) {
                ce9 a = a(tqcVar.getViewPages()[i]);
                if (a != null) {
                    ul.X3(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public ce9 getListView() {
        return a(this.n.getCurrentView());
    }

    public tqc getViewPager() {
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

    public void setCacheModel(h81 h81Var) {
        this.h = h81Var;
        d();
    }

    public void setDelegate(p81 p81Var) {
        this.G = p81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(svb.x0(null, svb.y8, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
