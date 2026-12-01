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
public abstract class i81 extends FrameLayout implements vsb, po7 {
    public static final int H = 0;
    public boolean E;
    public final fb F;
    public x71 G;
    public final qd0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final wnc d;
    public final e e;
    public final ArrayList f;
    public p71 h;
    public final xnc n;
    public final g81[] r;
    public w71 s;
    public int w;
    public final wpa x;
    public int y;

    public i81(Context context, e eVar, k15 k15Var, wpa wpaVar) {
        super(context);
        xnc yb9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        g81[] g81VarArr = new g81[5];
        this.r = g81VarArr;
        this.F = new fb(this, (byte) 1);
        this.e = eVar;
        this.x = wpaVar;
        if (wpaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        g81VarArr[0] = new g81(ve6.M0(2131750753, null), 0, new y71(this));
        g81VarArr[1] = new g81(ve6.M0(2131748397, null), 1, new d81(this));
        g81VarArr[2] = new g81(ve6.M0(2131745134, null), 2, new a81(this));
        g81VarArr[3] = new g81(ve6.M0(2131748065, null), 3, new f81(this));
        int i = 0;
        while (true) {
            g81[] g81VarArr2 = this.r;
            if (i >= g81VarArr2.length) {
                break;
            }
            g81 g81Var = g81VarArr2[i];
            if (g81Var != null) {
                this.f.add(i, g81Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (wpaVar == null) {
            yb9Var = new xnc(getContext(), null);
        } else {
            yb9Var = new yb9(context, eVar.getResourceProvider(), wpaVar);
        }
        this.n = yb9Var;
        yb9Var.setAllowDisallowInterceptTouch(false);
        if (k15Var != null) {
            k15Var.c(yb9Var);
        }
        if (k15Var == null && wpaVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(yb9Var, uxe.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        wnc k = yb9Var.k(k15Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, uxe.c(48.0f, -1));
        if (k15Var != null) {
            frameLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        }
        addView(frameLayout, uxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        yb9Var.setAdapter(new t71(this, context, k15Var, eVar, wpaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        aub.h(ctb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, uxe.c(48.0f, -1));
        gl.U3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qd0 qd0Var = new qd0(true);
        this.a = qd0Var;
        imageView.setImageDrawable(qd0Var);
        int i2 = ctb.y8;
        qd0Var.a(ctb.w0(null, i2, false));
        int i3 = ctb.z8;
        rf0 f0 = ctb.f0(ctb.w0(null, i3, false), 1, -1);
        wtb M = aub.M(i3);
        imageView.setBackground(f0);
        aub.j(imageView, f0, null, M, null);
        imageView.setContentDescription(ve6.M0(2131751998, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final i81 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i81 i81Var = this.b;
                switch (b) {
                    case 0:
                        i81Var.G.H();
                        return;
                    default:
                        i81Var.G.clear();
                        return;
                }
            }
        });
        hn hnVar = new hn(context, true, true, true);
        hnVar.setTextSize(gl.M(18.0f));
        hnVar.setTypeface(gl.o());
        aub.U(hnVar, i2, null);
        linearLayout.addView(hnVar, uxe.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(hnVar);
        r7 r7Var = new r7(context, null, ctb.w0(null, i3, false), ctb.w0(null, i2, false), false, null);
        r7Var.setIcon(2131232100);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            wtb M2 = aub.M(i3);
            r7Var.setBackground(background);
            aub.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            aub.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(ve6.M0(2131751555, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
        this.b.add(r7Var);
        r7Var.setOnClickListener(new View.OnClickListener(this) {
            public final i81 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                i81 i81Var = this.b;
                switch (b) {
                    case 0:
                        i81Var.G.H();
                        return;
                    default:
                        i81Var.G.clear();
                        return;
                }
            }
        });
    }

    public final tb9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof h81) {
            return ((h81) view).a;
        }
        return (tb9) view;
    }

    public final void b(o71 o71Var, z71 z71Var) {
        boolean z;
        tb9 listView = getListView();
        if (z71Var.e == 2) {
            if (listView.getAdapter() instanceof a81) {
                a81 a81Var = (a81) listView.getAdapter();
                PhotoViewer r0 = PhotoViewer.r0();
                e eVar = this.e;
                r0.T1(null, eVar, null);
                w71 w71Var = this.s;
                if (w71Var == null) {
                    w71Var = new w71(this);
                    this.s = w71Var;
                }
                w71Var.a = listView;
                File file = o71Var.a;
                File file2 = o71Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    gl.t2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (o71Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new sr6(0, path, 0, z, 0, 0));
                    PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (z71Var.e == 3) {
            if (MediaController.z().H(o71Var.f)) {
                if (!MediaController.z().G()) {
                    MediaController.z().U(o71Var.f, true);
                    return;
                } else {
                    MediaController.z().V(o71Var.f);
                    return;
                }
            }
            MediaController.z().V(o71Var.f);
        }
    }

    public final void c(b81 b81Var, d81 d81Var, tb9 tb9Var) {
        ArrayList arrayList = d81Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        w71 w71Var = this.s;
        if (w71Var == null) {
            w71Var = new w71(this);
            this.s = w71Var;
        }
        w71Var.a = tb9Var;
        if (arrayList.indexOf(b81Var) >= 0) {
            PhotoViewer.r0().o1(d81Var.r, arrayList.indexOf(b81Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i81.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            xnc xncVar = this.n;
            if (i < xncVar.getViewPages().length) {
                tb9 a = a(xncVar.getViewPages()[i]);
                if (a != null) {
                    gl.W3(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public tb9 getListView() {
        return a(this.n.getCurrentView());
    }

    public xnc getViewPager() {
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

    public void setCacheModel(p71 p71Var) {
        this.h = p71Var;
        d();
    }

    public void setDelegate(x71 x71Var) {
        this.G = x71Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(ctb.w0(null, ctb.y8, false));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
