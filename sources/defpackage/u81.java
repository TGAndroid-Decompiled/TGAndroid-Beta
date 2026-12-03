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
public abstract class u81 extends FrameLayout implements otb, ep7 {
    public static final int H = 0;
    public boolean E;
    public final gb F;
    public j81 G;
    public final de0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final uoc d;
    public final e e;
    public final ArrayList f;
    public b81 h;
    public final voc n;
    public final s81[] r;
    public i81 s;
    public int w;
    public final mqa x;
    public int y;

    public u81(Context context, e eVar, d25 d25Var, mqa mqaVar) {
        super(context);
        voc pc9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        s81[] s81VarArr = new s81[5];
        this.r = s81VarArr;
        this.F = new gb(this, (byte) 1);
        this.e = eVar;
        this.x = mqaVar;
        if (mqaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        s81VarArr[0] = new s81(of6.M0(2131750753, null), 0, new k81(this));
        s81VarArr[1] = new s81(of6.M0(2131748394, null), 1, new p81(this));
        s81VarArr[2] = new s81(of6.M0(2131745129, null), 2, new m81(this));
        s81VarArr[3] = new s81(of6.M0(2131748062, null), 3, new r81(this));
        int i = 0;
        while (true) {
            s81[] s81VarArr2 = this.r;
            if (i >= s81VarArr2.length) {
                break;
            }
            s81 s81Var = s81VarArr2[i];
            if (s81Var != null) {
                this.f.add(i, s81Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (mqaVar == null) {
            pc9Var = new voc(getContext(), null);
        } else {
            pc9Var = new pc9(context, eVar.getResourceProvider(), mqaVar);
        }
        this.n = pc9Var;
        pc9Var.setAllowDisallowInterceptTouch(false);
        if (d25Var != null) {
            d25Var.c(pc9Var);
        }
        if (d25Var == null && mqaVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(pc9Var, sye.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        uoc k = pc9Var.k(d25Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, sye.c(48.0f, -1));
        if (d25Var != null) {
            frameLayout.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
        }
        addView(frameLayout, sye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        pc9Var.setAdapter(new f81(this, context, d25Var, eVar, mqaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        uub.h(wtb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, sye.c(48.0f, -1));
        ol.U3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        de0 de0Var = new de0(true);
        this.a = de0Var;
        imageView.setImageDrawable(de0Var);
        int i2 = wtb.y8;
        de0Var.a(wtb.w0(null, i2, false));
        int i3 = wtb.z8;
        eg0 f0 = wtb.f0(wtb.w0(null, i3, false), 1, -1);
        qub M = uub.M(i3);
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, null);
        imageView.setContentDescription(of6.M0(2131751998, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(ol.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final u81 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u81 u81Var = this.b;
                switch (b) {
                    case 0:
                        u81Var.G.w();
                        return;
                    default:
                        u81Var.G.clear();
                        return;
                }
            }
        });
        un unVar = new un(context, true, true, true);
        unVar.setTextSize(ol.M(18.0f));
        unVar.setTypeface(ol.o());
        uub.U(unVar, i2, null);
        linearLayout.addView(unVar, sye.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(unVar);
        r7 r7Var = new r7(context, null, wtb.w0(null, i3, false), wtb.w0(null, i2, false), false, null);
        r7Var.setIcon(2131232100);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            qub M2 = uub.M(i3);
            r7Var.setBackground(background);
            uub.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            uub.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(of6.M0(2131751555, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(ol.M(54.0f), -1));
        this.b.add(r7Var);
        r7Var.setOnClickListener(new View.OnClickListener(this) {
            public final u81 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                u81 u81Var = this.b;
                switch (b) {
                    case 0:
                        u81Var.G.w();
                        return;
                    default:
                        u81Var.G.clear();
                        return;
                }
            }
        });
    }

    public final lc9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof t81) {
            return ((t81) view).a;
        }
        return (lc9) view;
    }

    public final void b(a81 a81Var, l81 l81Var) {
        boolean z;
        lc9 listView = getListView();
        if (l81Var.e == 2) {
            if (listView.getAdapter() instanceof m81) {
                m81 m81Var = (m81) listView.getAdapter();
                PhotoViewer r0 = PhotoViewer.r0();
                e eVar = this.e;
                r0.T1(null, eVar, null);
                i81 i81Var = this.s;
                if (i81Var == null) {
                    i81Var = new i81(this);
                    this.s = i81Var;
                }
                i81Var.a = listView;
                File file = a81Var.a;
                File file2 = a81Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    ol.t2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (a81Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new ks6(0, path, 0, z, 0, 0));
                    PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (l81Var.e == 3) {
            if (MediaController.y().G(a81Var.f)) {
                if (!MediaController.y().F()) {
                    MediaController.y().T(a81Var.f, true);
                    return;
                } else {
                    MediaController.y().U(a81Var.f);
                    return;
                }
            }
            MediaController.y().U(a81Var.f);
        }
    }

    public final void c(n81 n81Var, p81 p81Var, lc9 lc9Var) {
        ArrayList arrayList = p81Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        i81 i81Var = this.s;
        if (i81Var == null) {
            i81Var = new i81(this);
            this.s = i81Var;
        }
        i81Var.a = lc9Var;
        if (arrayList.indexOf(n81Var) >= 0) {
            PhotoViewer.r0().o1(p81Var.r, arrayList.indexOf(n81Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u81.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            voc vocVar = this.n;
            if (i < vocVar.getViewPages().length) {
                lc9 a = a(vocVar.getViewPages()[i]);
                if (a != null) {
                    ol.W3(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public lc9 getListView() {
        return a(this.n.getCurrentView());
    }

    public voc getViewPager() {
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

    public void setCacheModel(b81 b81Var) {
        this.h = b81Var;
        d();
    }

    public void setDelegate(j81 j81Var) {
        this.G = j81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(wtb.w0(null, wtb.y8, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
