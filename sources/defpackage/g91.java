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
public abstract class g91 extends FrameLayout implements bwb, rq7 {
    public static final int H = 0;
    public boolean E;
    public final ib F;
    public v81 G;
    public final oe0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final brc d;
    public final e e;
    public final ArrayList f;
    public m81 h;
    public final crc n;
    public final e91[] r;
    public t81 s;
    public int w;
    public final vsa x;
    public int y;

    public g91(Context context, e eVar, y35 y35Var, vsa vsaVar) {
        super(context);
        crc bf9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        e91[] e91VarArr = new e91[5];
        this.r = e91VarArr;
        this.F = new ib(this, (byte) 1);
        this.e = eVar;
        this.x = vsaVar;
        if (vsaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        e91VarArr[0] = new e91(jh6.M0(2131750755, null), 0, new w81(this));
        e91VarArr[1] = new e91(jh6.M0(2131748378, null), 1, new b91(this));
        e91VarArr[2] = new e91(jh6.M0(2131745064, null), 2, new y81(this));
        e91VarArr[3] = new e91(jh6.M0(2131748046, null), 3, new d91(this));
        int i = 0;
        while (true) {
            e91[] e91VarArr2 = this.r;
            if (i >= e91VarArr2.length) {
                break;
            }
            e91 e91Var = e91VarArr2[i];
            if (e91Var != null) {
                this.f.add(i, e91Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (vsaVar == null) {
            bf9Var = new crc(getContext(), null);
        } else {
            bf9Var = new bf9(context, eVar.getResourceProvider(), vsaVar);
        }
        this.n = bf9Var;
        bf9Var.setAllowDisallowInterceptTouch(false);
        if (y35Var != null) {
            y35Var.c(bf9Var);
        }
        if (y35Var == null && vsaVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(bf9Var, b1f.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        brc k = bf9Var.k(y35Var != null ? -2 : 3, true);
        this.d = k;
        frameLayout.addView(k, b1f.c(48.0f, -1));
        if (y35Var != null) {
            frameLayout.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
        }
        addView(frameLayout, b1f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        bf9Var.setAdapter(new q81(this, context, y35Var, eVar, vsaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        hxb.h(jwb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, b1f.c(48.0f, -1));
        am.W3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        oe0 oe0Var = new oe0(true);
        this.a = oe0Var;
        imageView.setImageDrawable(oe0Var);
        int i2 = jwb.y8;
        oe0Var.a(jwb.x0(null, i2, false));
        int i3 = jwb.z8;
        pg0 f0 = jwb.f0(jwb.x0(null, i3, false), 1, -1);
        dxb M = hxb.M(i3);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M, null);
        imageView.setContentDescription(jh6.M0(2131752000, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(am.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final g91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g91 g91Var = this.b;
                switch (b) {
                    case 0:
                        g91Var.G.z();
                        return;
                    default:
                        g91Var.G.clear();
                        return;
                }
            }
        });
        io ioVar = new io(context, true, true, true);
        ioVar.setTextSize(am.M(18.0f));
        ioVar.setTypeface(am.o());
        hxb.U(ioVar, i2, null);
        linearLayout.addView(ioVar, b1f.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(ioVar);
        t7 t7Var = new t7(context, null, jwb.x0(null, i3, false), jwb.x0(null, i2, false), false, null);
        t7Var.setIcon(2131232102);
        if (t7Var.getBackground() != null) {
            Drawable background = t7Var.getBackground();
            dxb M2 = hxb.M(i3);
            t7Var.setBackground(background);
            hxb.j(t7Var, background, null, M2, null);
        }
        if (t7Var.getIconView() != null) {
            hxb.s(t7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        t7Var.setContentDescription(jh6.M0(2131751557, null));
        t7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(t7Var, new LinearLayout.LayoutParams(am.M(54.0f), -1));
        this.b.add(t7Var);
        t7Var.setOnClickListener(new View.OnClickListener(this) {
            public final g91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                g91 g91Var = this.b;
                switch (b) {
                    case 0:
                        g91Var.G.z();
                        return;
                    default:
                        g91Var.G.clear();
                        return;
                }
            }
        });
    }

    public final ye9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof f91) {
            return ((f91) view).a;
        }
        return (ye9) view;
    }

    public final void b(l81 l81Var, x81 x81Var) {
        boolean z;
        ye9 listView = getListView();
        if (x81Var.e == 2) {
            if (listView.getAdapter() instanceof y81) {
                y81 y81Var = (y81) listView.getAdapter();
                PhotoViewer r0 = PhotoViewer.r0();
                e eVar = this.e;
                r0.T1(null, eVar, null);
                t81 t81Var = this.s;
                if (t81Var == null) {
                    t81Var = new t81(this);
                    this.s = t81Var;
                }
                t81Var.a = listView;
                File file = l81Var.a;
                File file2 = l81Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    am.v2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (l81Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new vt6(0, path, 0, z, 0, 0));
                    PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (x81Var.e == 3) {
            if (MediaController.y().I(l81Var.f)) {
                if (!MediaController.y().H()) {
                    MediaController.y().Q(l81Var.f, true);
                    return;
                } else {
                    MediaController.y().R(l81Var.f);
                    return;
                }
            }
            MediaController.y().R(l81Var.f);
        }
    }

    public final void c(z81 z81Var, b91 b91Var, ye9 ye9Var) {
        ArrayList arrayList = b91Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        t81 t81Var = this.s;
        if (t81Var == null) {
            t81Var = new t81(this);
            this.s = t81Var;
        }
        t81Var.a = ye9Var;
        if (arrayList.indexOf(z81Var) >= 0) {
            PhotoViewer.r0().o1(b91Var.r, arrayList.indexOf(z81Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g91.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            crc crcVar = this.n;
            if (i < crcVar.getViewPages().length) {
                ye9 a = a(crcVar.getViewPages()[i]);
                if (a != null) {
                    am.Y3(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public ye9 getListView() {
        return a(this.n.getCurrentView());
    }

    public crc getViewPager() {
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

    public void setCacheModel(m81 m81Var) {
        this.h = m81Var;
        d();
    }

    public void setDelegate(v81 v81Var) {
        this.G = v81Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(jwb.x0(null, jwb.y8, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
