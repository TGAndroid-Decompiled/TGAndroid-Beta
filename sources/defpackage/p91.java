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
public abstract class p91 extends FrameLayout implements tie, yr7 {
    public static final int K = 0;
    public boolean H;
    public final hb I;
    public e91 J;
    public final ff0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final sff d;
    public final e e;
    public final ArrayList f;
    public w81 h;
    public final tff n;
    public final n91[] r;
    public d91 s;
    public int w;
    public final msa x;
    public int y;

    public p91(Context context, e eVar, c65 c65Var, msa msaVar) {
        super(context);
        tff mf9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        n91[] n91VarArr = new n91[5];
        this.r = n91VarArr;
        this.I = new hb(this, (byte) 1);
        this.e = eVar;
        this.x = msaVar;
        if (msaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        n91VarArr[0] = new n91(ki6.M0(2131750719, null), 0, new f91(this));
        n91VarArr[1] = new n91(ki6.M0(2131748290, null), 1, new k91(this));
        n91VarArr[2] = new n91(ki6.M0(2131744970, null), 2, new h91(this));
        n91VarArr[3] = new n91(ki6.M0(2131747953, null), 3, new m91(this));
        int i = 0;
        while (true) {
            n91[] n91VarArr2 = this.r;
            if (i >= n91VarArr2.length) {
                break;
            }
            n91 n91Var = n91VarArr2[i];
            if (n91Var != null) {
                this.f.add(i, n91Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (msaVar == null) {
            mf9Var = new tff(getContext(), null);
        } else {
            mf9Var = new mf9(context, eVar.getResourceProvider(), msaVar);
        }
        this.n = mf9Var;
        mf9Var.setAllowDisallowInterceptTouch(false);
        if (c65Var != null) {
            c65Var.c(mf9Var);
        }
        if (c65Var == null && msaVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(mf9Var, nqh.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        sff l = mf9Var.l(c65Var != null ? -2 : 3, true);
        this.d = l;
        frameLayout.addView(l, nqh.c(48.0f, -1));
        if (c65Var != null) {
            frameLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        }
        addView(frameLayout, nqh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        mf9Var.setAdapter(new a91(this, context, c65Var, eVar, msaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        cke.h(aje.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, nqh.c(48.0f, -1));
        nm.Y3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ff0 ff0Var = new ff0(true);
        this.a = ff0Var;
        imageView.setImageDrawable(ff0Var);
        int i2 = aje.s8;
        ff0Var.a(aje.v0(null, i2, false));
        int i3 = aje.t8;
        wu9 d0 = aje.d0(aje.v0(null, i3, false), 1, -1);
        yje M = cke.M(i3);
        imageView.setBackground(d0);
        cke.j(imageView, d0, null, M, null);
        imageView.setContentDescription(ki6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final p91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p91 p91Var = this.b;
                switch (b) {
                    case 0:
                        p91Var.J.M0();
                        return;
                    default:
                        p91Var.J.clear();
                        return;
                }
            }
        });
        vo voVar = new vo(context, true, true, true);
        voVar.setTextSize(nm.M(18.0f));
        voVar.setTypeface(nm.o());
        cke.U(voVar, i2, null);
        linearLayout.addView(voVar, nqh.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(voVar);
        r7 r7Var = new r7(context, null, aje.v0(null, i3, false), aje.v0(null, i2, false), false, null);
        r7Var.setIcon(2131232107);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            yje M2 = cke.M(i3);
            r7Var.setBackground(background);
            cke.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            cke.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(ki6.M0(2131751521, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
        this.b.add(r7Var);
        r7Var.setOnClickListener(new View.OnClickListener(this) {
            public final p91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                p91 p91Var = this.b;
                switch (b) {
                    case 0:
                        p91Var.J.M0();
                        return;
                    default:
                        p91Var.J.clear();
                        return;
                }
            }
        });
    }

    public final kf9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof o91) {
            return ((o91) view).a;
        }
        return (kf9) view;
    }

    public final void b(v81 v81Var, g91 g91Var) {
        boolean z;
        kf9 listView = getListView();
        if (g91Var.e == 2) {
            if (listView.getAdapter() instanceof h91) {
                h91 h91Var = (h91) listView.getAdapter();
                PhotoViewer s0 = PhotoViewer.s0();
                e eVar = this.e;
                s0.U1(null, eVar, null);
                d91 d91Var = this.s;
                if (d91Var == null) {
                    d91Var = new d91(this);
                    this.s = d91Var;
                }
                d91Var.a = listView;
                File file = v81Var.a;
                File file2 = v81Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    nm.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (v81Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new uu6(0, path, 0, z, 0, 0));
                    PhotoViewer.s0().p1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (g91Var.e == 3) {
            if (MediaController.x().H(v81Var.f)) {
                if (!MediaController.x().G()) {
                    MediaController.x().P(v81Var.f, true);
                    return;
                } else {
                    MediaController.x().Q(v81Var.f);
                    return;
                }
            }
            MediaController.x().Q(v81Var.f);
        }
    }

    public final void c(i91 i91Var, k91 k91Var, kf9 kf9Var) {
        ArrayList arrayList = k91Var.e;
        PhotoViewer.s0().U1(null, this.e, null);
        d91 d91Var = this.s;
        if (d91Var == null) {
            d91Var = new d91(this);
            this.s = d91Var;
        }
        d91Var.a = kf9Var;
        if (arrayList.indexOf(i91Var) >= 0) {
            PhotoViewer.s0().p1(k91Var.r, arrayList.indexOf(i91Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p91.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            tff tffVar = this.n;
            if (i < tffVar.getViewPages().length) {
                kf9 a = a(tffVar.getViewPages()[i]);
                if (a != null) {
                    nm.a4(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public kf9 getListView() {
        return a(this.n.getCurrentView());
    }

    public tff getViewPager() {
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

    public void setCacheModel(w81 w81Var) {
        this.h = w81Var;
        d();
    }

    public void setDelegate(e91 e91Var) {
        this.J = e91Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(aje.v0(null, aje.s8, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
