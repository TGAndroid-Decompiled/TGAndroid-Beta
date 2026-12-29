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
public abstract class q91 extends FrameLayout implements rle, dt7 {
    public static final int K = 0;
    public boolean H;
    public final hb I;
    public f91 J;
    public final ff0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final pjf d;
    public final e e;
    public final ArrayList f;
    public x81 h;
    public final qjf n;
    public final o91[] r;
    public e91 s;
    public int w;
    public final fua x;
    public int y;

    public q91(Context context, e eVar, d65 d65Var, fua fuaVar) {
        super(context);
        qjf eh9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        o91[] o91VarArr = new o91[5];
        this.r = o91VarArr;
        this.I = new hb(this, (byte) 1);
        this.e = eVar;
        this.x = fuaVar;
        if (fuaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        o91VarArr[0] = new o91(fj6.M0(2131750719, null), 0, new g91(this));
        o91VarArr[1] = new o91(fj6.M0(2131748257, null), 1, new l91(this));
        o91VarArr[2] = new o91(fj6.M0(2131744937, null), 2, new i91(this));
        o91VarArr[3] = new o91(fj6.M0(2131747920, null), 3, new n91(this));
        int i = 0;
        while (true) {
            o91[] o91VarArr2 = this.r;
            if (i >= o91VarArr2.length) {
                break;
            }
            o91 o91Var = o91VarArr2[i];
            if (o91Var != null) {
                this.f.add(i, o91Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (fuaVar == null) {
            eh9Var = new qjf(getContext(), null);
        } else {
            eh9Var = new eh9(context, eVar.getResourceProvider(), fuaVar);
        }
        this.n = eh9Var;
        eh9Var.setAllowDisallowInterceptTouch(false);
        if (d65Var != null) {
            d65Var.c(eh9Var);
        }
        if (d65Var == null && fuaVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(eh9Var, euh.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        pjf l = eh9Var.l(d65Var != null ? -2 : 3, true);
        this.d = l;
        frameLayout.addView(l, euh.c(48.0f, -1));
        if (d65Var != null) {
            frameLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        }
        addView(frameLayout, euh.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        eh9Var.setAdapter(new b91(this, context, d65Var, eVar, fuaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        ane.h(yle.X5, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, euh.c(48.0f, -1));
        nm.Y3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ff0 ff0Var = new ff0(true);
        this.a = ff0Var;
        imageView.setImageDrawable(ff0Var);
        int i2 = yle.s8;
        ff0Var.a(yle.v0(null, i2, false));
        int i3 = yle.t8;
        qw9 d0 = yle.d0(yle.v0(null, i3, false), 1, -1);
        wme M = ane.M(i3);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, null);
        imageView.setContentDescription(fj6.M0(2131751964, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final q91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q91 q91Var = this.b;
                switch (b) {
                    case 0:
                        q91Var.J.M0();
                        return;
                    default:
                        q91Var.J.clear();
                        return;
                }
            }
        });
        vo voVar = new vo(context, true, true, true);
        voVar.setTextSize(nm.M(18.0f));
        voVar.setTypeface(nm.o());
        ane.U(voVar, i2, null);
        linearLayout.addView(voVar, euh.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(voVar);
        r7 r7Var = new r7(context, null, yle.v0(null, i3, false), yle.v0(null, i2, false), false, null);
        r7Var.setIcon(2131232107);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            wme M2 = ane.M(i3);
            r7Var.setBackground(background);
            ane.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            ane.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(fj6.M0(2131751521, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(nm.M(54.0f), -1));
        this.b.add(r7Var);
        r7Var.setOnClickListener(new View.OnClickListener(this) {
            public final q91 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                q91 q91Var = this.b;
                switch (b) {
                    case 0:
                        q91Var.J.M0();
                        return;
                    default:
                        q91Var.J.clear();
                        return;
                }
            }
        });
    }

    public final ch9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof p91) {
            return ((p91) view).a;
        }
        return (ch9) view;
    }

    public final void b(w81 w81Var, h91 h91Var) {
        boolean z;
        ch9 listView = getListView();
        if (h91Var.e == 2) {
            if (listView.getAdapter() instanceof i91) {
                i91 i91Var = (i91) listView.getAdapter();
                PhotoViewer s0 = PhotoViewer.s0();
                e eVar = this.e;
                s0.U1(null, eVar, null);
                e91 e91Var = this.s;
                if (e91Var == null) {
                    e91Var = new e91(this);
                    this.s = e91Var;
                }
                e91Var.a = listView;
                File file = w81Var.a;
                File file2 = w81Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    nm.w2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (w81Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new bw6(0, path, 0, z, 0, 0));
                    PhotoViewer.s0().p1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (h91Var.e == 3) {
            if (MediaController.x().H(w81Var.f)) {
                if (!MediaController.x().G()) {
                    MediaController.x().P(w81Var.f, true);
                    return;
                } else {
                    MediaController.x().Q(w81Var.f);
                    return;
                }
            }
            MediaController.x().Q(w81Var.f);
        }
    }

    public final void c(j91 j91Var, l91 l91Var, ch9 ch9Var) {
        ArrayList arrayList = l91Var.e;
        PhotoViewer.s0().U1(null, this.e, null);
        e91 e91Var = this.s;
        if (e91Var == null) {
            e91Var = new e91(this);
            this.s = e91Var;
        }
        e91Var.a = ch9Var;
        if (arrayList.indexOf(j91Var) >= 0) {
            PhotoViewer.s0().p1(l91Var.r, arrayList.indexOf(j91Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q91.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            qjf qjfVar = this.n;
            if (i < qjfVar.getViewPages().length) {
                ch9 a = a(qjfVar.getViewPages()[i]);
                if (a != null) {
                    nm.a4(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public ch9 getListView() {
        return a(this.n.getCurrentView());
    }

    public qjf getViewPager() {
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

    public void setCacheModel(x81 x81Var) {
        this.h = x81Var;
        d();
    }

    public void setDelegate(f91 f91Var) {
        this.J = f91Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(yle.v0(null, yle.s8, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
