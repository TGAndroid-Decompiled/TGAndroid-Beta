package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
public final class vhf extends FrameLayout implements tue {
    public final wue a;
    public final wf0 b;
    public final yg0 c;
    public final kpa d;
    public final ImageView e;
    public final nd0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public vhf(Context context, wue wueVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        float f5;
        float f6;
        float f7;
        float f8;
        this.r = zhf.w0;
        this.x = true;
        this.a = wueVar;
        this.s = ave.u0(ave.s6, wueVar);
        this.w = ave.u0(ave.h6, wueVar);
        this.f = new nd0((wue) null);
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.setRoundRadius(pm.M(24.0f));
        boolean z = rf6.a0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i6 = i | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 11.0f;
        }
        if (z) {
            f2 = 11.0f;
        } else {
            f2 = 0.0f;
        }
        addView(wf0Var, g2i.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        yg0 yg0Var = new yg0(context, (byte) 6);
        this.c = yg0Var;
        ws7.i(yg0Var);
        bwe.W(yg0Var, ave.A6, wueVar);
        yg0Var.setTextSize(17);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        yg0Var.setGravity(i2 | 48);
        boolean z2 = rf6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i7 = i3 | 48;
        if (z2) {
            f3 = 28.0f;
        } else {
            f3 = 72.0f;
        }
        if (z2) {
            f4 = 72.0f;
        } else {
            f4 = 28.0f;
        }
        addView(yg0Var, g2i.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        kpa kpaVar = new kpa(context);
        this.d = kpaVar;
        kpaVar.setTextSize(14);
        if (rf6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        kpaVar.setGravity(i4 | 48);
        boolean z3 = rf6.a0;
        if (z3) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i8 = i5 | 48;
        if (z3) {
            f5 = 28.0f;
        } else {
            f5 = 72.0f;
        }
        if (z3) {
            f6 = 72.0f;
        } else {
            f6 = 28.0f;
        }
        addView(kpaVar, g2i.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bwe.s(imageView, ave.g6, wueVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = rf6.a0;
        int i9 = (z4 ? 5 : 3) | 16;
        if (z4) {
            f7 = 0.0f;
        } else {
            f7 = 16.0f;
        }
        if (z4) {
            f8 = 16.0f;
        } else {
            f8 = 0.0f;
        }
        addView(imageView, g2i.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        iqb iqbVar;
        s8d s8dVar;
        String str2;
        t9d t9dVar;
        float f;
        wf0 wf0Var = this.b;
        kpa kpaVar = this.d;
        yg0 yg0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            yg0Var.k("");
            kpaVar.l("", false);
            wf0Var.setImageDrawable(null);
            return;
        }
        this.h = str;
        if (tLObject instanceof s8d) {
            s8dVar = (s8d) tLObject;
            iqbVar = null;
        } else if (tLObject instanceof iqb) {
            iqbVar = (iqb) tLObject;
            s8dVar = null;
        } else {
            iqbVar = null;
            s8dVar = null;
        }
        nd0 nd0Var = this.f;
        if (s8dVar != null) {
            nd0Var.p(s8dVar);
        } else if (iqbVar != null) {
            nd0Var.o(iqbVar);
        } else {
            nd0Var.j(this.n, "#", null, null);
        }
        if (s8dVar != null) {
            str2 = iif.r(s8dVar);
        } else {
            str2 = iqbVar.title;
        }
        yg0Var.k(str2);
        if (this.h != null) {
            kpaVar.setTextColor(this.s);
            kpaVar.l(this.h, false);
            if (wf0Var != null) {
                wf0Var.g(s8dVar, nd0Var);
            }
        } else if (s8dVar != null) {
            if (s8dVar.bot) {
                kpaVar.setTextColor(this.s);
                if (s8dVar.bot_chat_history) {
                    kpaVar.l(rf6.M0(2131752889, null), false);
                } else {
                    kpaVar.l(rf6.M0(2131752890, null), false);
                }
            } else {
                long j = s8dVar.id;
                int i = this.r;
                if (j != zhf.h(i).e() && (((t9dVar = s8dVar.status) == null || t9dVar.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !gg7.w1(i).f0.containsKey(Long.valueOf(s8dVar.id)))) {
                    kpaVar.setTextColor(this.s);
                    kpaVar.l(rf6.d0(i, s8dVar, null, null), false);
                } else {
                    kpaVar.setTextColor(this.w);
                    kpaVar.l(rf6.M0(2131747358, null), false);
                }
            }
            wf0Var.g(s8dVar, nd0Var);
        } else if (iqbVar != null) {
            kpaVar.setTextColor(this.s);
            if (gd2.T(iqbVar) && !iqbVar.megagroup) {
                int i2 = iqbVar.participants_count;
                if (i2 != 0) {
                    kpaVar.l(rf6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!gd2.t0(iqbVar)) {
                    kpaVar.l(rf6.M0(2131752258, null), false);
                } else {
                    kpaVar.l(rf6.M0(2131752247, null), false);
                }
            } else {
                int i3 = iqbVar.participants_count;
                if (i3 != 0) {
                    kpaVar.l(rf6.G(i3, "Members", new Object[0]), false);
                } else if (iqbVar.has_geo) {
                    kpaVar.l(rf6.M0(2131748248, null), false);
                } else if (!gd2.t0(iqbVar)) {
                    kpaVar.l(rf6.M0(2131748247, null), false);
                } else {
                    kpaVar.l(rf6.M0(2131748244, null), false);
                }
            }
            wf0Var.g(iqbVar, nd0Var);
        } else {
            wf0Var.setImageDrawable(nd0Var);
        }
        if (iqbVar != null && iqbVar.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        wf0Var.setRoundRadius(pm.M(f));
        ImageView imageView = this.e;
        if (imageView.getVisibility() == 0) {
            imageView.setVisibility(8);
            imageView.setImageResource(0);
            return;
        }
        imageView.getVisibility();
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(70.0f), 1073741824));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            wue wueVar = this.a;
            if (this.x) {
                this.s = ave.u0(ave.s6, wueVar);
                this.w = ave.u0(ave.h6, wueVar);
            }
            kpa kpaVar = this.d;
            if (kpaVar != null) {
                int textColor = kpaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    kpaVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    kpaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
