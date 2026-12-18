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
public abstract class aa1 extends FrameLayout implements c6c, wx7 {
    public static final int K = 0;
    public boolean H;
    public final jb I;
    public p91 J;
    public final af0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final o3d d;
    public final e e;
    public final ArrayList f;
    public g91 h;
    public final p3d n;
    public final y91[] r;
    public n91 s;
    public int w;
    public final e2b x;
    public int y;

    public aa1(Context context, e eVar, b95 b95Var, e2b e2bVar) {
        super(context);
        p3d en9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        y91[] y91VarArr = new y91[5];
        this.r = y91VarArr;
        this.I = new jb(this, (byte) 1);
        this.e = eVar;
        this.x = e2bVar;
        if (e2bVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        y91VarArr[0] = new y91(on6.M0(2131750755, null), 0, new q91(this));
        y91VarArr[1] = new y91(on6.M0(2131748333, null), 1, new v91(this));
        y91VarArr[2] = new y91(on6.M0(2131745012, null), 2, new s91(this));
        y91VarArr[3] = new y91(on6.M0(2131747994, null), 3, new x91(this));
        int i = 0;
        while (true) {
            y91[] y91VarArr2 = this.r;
            if (i >= y91VarArr2.length) {
                break;
            }
            y91 y91Var = y91VarArr2[i];
            if (y91Var != null) {
                this.f.add(i, y91Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (e2bVar == null) {
            en9Var = new p3d(getContext(), null);
        } else {
            en9Var = new en9(context, eVar.getResourceProvider(), e2bVar);
        }
        this.n = en9Var;
        en9Var.setAllowDisallowInterceptTouch(false);
        if (b95Var != null) {
            b95Var.c(en9Var);
        }
        if (b95Var == null && e2bVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(en9Var, zdf.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        o3d n = en9Var.n(b95Var != null ? -2 : 3, true);
        this.d = n;
        frameLayout.addView(n, zdf.c(48.0f, -1));
        if (b95Var != null) {
            frameLayout.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
        }
        addView(frameLayout, zdf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        en9Var.setAdapter(new k91(this, context, b95Var, eVar, e2bVar));
        LinearLayout linearLayout = new LinearLayout(context);
        m7c.h(j6c.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, zdf.c(48.0f, -1));
        cm.W3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        af0 af0Var = new af0(true);
        this.a = af0Var;
        imageView.setImageDrawable(af0Var);
        int i2 = j6c.s8;
        af0Var.a(j6c.v0(null, i2, false));
        int i3 = j6c.t8;
        w2a c0 = j6c.c0(j6c.v0(null, i3, false), 1, -1);
        i7c M = m7c.M(i3);
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, null);
        imageView.setContentDescription(on6.M0(2131752000, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(cm.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final aa1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                aa1 aa1Var = this.b;
                switch (b) {
                    case 0:
                        aa1Var.J.l();
                        return;
                    default:
                        aa1Var.J.clear();
                        return;
                }
            }
        });
        ko koVar = new ko(context, true, true, true);
        koVar.setTextSize(cm.M(18.0f));
        koVar.setTypeface(cm.o());
        m7c.U(koVar, i2, null);
        linearLayout.addView(koVar, zdf.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(koVar);
        t7 t7Var = new t7(context, null, j6c.v0(null, i3, false), j6c.v0(null, i2, false), false, null);
        t7Var.setIcon(2131232106);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            i7c M2 = m7c.M(i3);
            t7Var.setBackground(background);
            m7c.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            m7c.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(on6.M0(2131751557, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(cm.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) {
            public final aa1 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                aa1 aa1Var = this.b;
                switch (b) {
                    case 0:
                        aa1Var.J.l();
                        return;
                    default:
                        aa1Var.J.clear();
                        return;
                }
            }
        });
    }

    public final bn9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof z91) {
            return ((z91) view).a;
        }
        return (bn9) view;
    }

    public final void b(f91 f91Var, r91 r91Var) {
        boolean z;
        bn9 listView = getListView();
        if (r91Var.e == 2) {
            if (listView.getAdapter() instanceof s91) {
                s91 s91Var = (s91) listView.getAdapter();
                PhotoViewer q0 = PhotoViewer.q0();
                e eVar = this.e;
                q0.T1(null, eVar, null);
                n91 n91Var = this.s;
                if (n91Var == null) {
                    n91Var = new n91(this);
                    this.s = n91Var;
                }
                n91Var.a = listView;
                File file = f91Var.a;
                File file2 = f91Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    cm.v2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (f91Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new p07(0, path, 0, z, 0, 0));
                    PhotoViewer.q0().o1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (r91Var.e == 3) {
            if (MediaController.x().H(f91Var.f)) {
                if (!MediaController.x().G()) {
                    MediaController.x().P(f91Var.f, true);
                    return;
                } else {
                    MediaController.x().Q(f91Var.f);
                    return;
                }
            }
            MediaController.x().Q(f91Var.f);
        }
    }

    public final void c(t91 t91Var, v91 v91Var, bn9 bn9Var) {
        ArrayList arrayList = v91Var.e;
        PhotoViewer.q0().T1(null, this.e, null);
        n91 n91Var = this.s;
        if (n91Var == null) {
            n91Var = new n91(this);
            this.s = n91Var;
        }
        n91Var.a = bn9Var;
        if (arrayList.indexOf(t91Var) >= 0) {
            PhotoViewer.q0().o1(v91Var.r, arrayList.indexOf(t91Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aa1.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            p3d p3dVar = this.n;
            if (i < p3dVar.getViewPages().length) {
                bn9 a = a(p3dVar.getViewPages()[i]);
                if (a != null) {
                    cm.Y3(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public bn9 getListView() {
        return a(this.n.getCurrentView());
    }

    public p3d getViewPager() {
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

    public void setCacheModel(g91 g91Var) {
        this.h = g91Var;
        d();
    }

    public void setDelegate(p91 p91Var) {
        this.J = p91Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(j6c.v0(null, j6c.s8, false));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
