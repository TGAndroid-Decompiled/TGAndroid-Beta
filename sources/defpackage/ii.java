package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.widget.LinearLayout;
public final class ii extends LinearLayout {
    public final byte a;
    public boolean b;
    public final Object c;
    public Object d;
    public final fv7 e;

    public ii(Activity activity, hi hiVar) {
        super(activity);
        this.a = (byte) 0;
        this.e = hiVar;
        this.c = new nqb(":", 18.0f, null);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        nqb nqbVar;
        String str;
        switch (this.a) {
            case 0:
                Object obj = this.c;
                int i = wtb.G6;
                ((nqb) obj).c((getWidth() - ((nqb) obj).c) / 2.0f, getHeight() / 2.0f, 1.0f, wtb.w0(null, i, false), canvas);
                if (!qf6.c0) {
                    if (((hi) this.e).getValue() % 24 < 12) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.b != z || (nqbVar = (nqb) this.d) == null) {
                        this.b = z;
                        if (z) {
                            str = "AM";
                        } else {
                            str = "PM";
                        }
                        nqbVar = new nqb(str, 18.0f, null);
                        this.d = nqbVar;
                    }
                    nqbVar.c((getWidth() / 2.0f) + pl.M(43.0f), (getHeight() / 2.0f) + pl.M(1.0f), 1.0f, wtb.w0(null, i, false), canvas);
                }
                super.dispatchDraw(canvas);
                return;
            default:
                super.dispatchDraw(canvas);
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        int i3 = 5;
        Object obj = this.c;
        fv7 fv7Var = this.e;
        switch (b) {
            case 1:
                mi miVar = (mi) fv7Var;
                li liVar = (li) this.d;
                fv7 fv7Var2 = (fv7) obj;
                this.b = true;
                Point point = pl.q;
                if (point.x > point.y) {
                    i3 = 3;
                }
                fv7Var2.setItemCount(i3);
                liVar.setItemCount(i3);
                miVar.setItemCount(i3);
                fv7Var2.getLayoutParams().height = pl.M(42.0f) * i3;
                liVar.getLayoutParams().height = pl.M(42.0f) * i3;
                miVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 2:
                pi piVar = (pi) fv7Var;
                ni niVar = (ni) this.d;
                fv7 fv7Var3 = (fv7) obj;
                this.b = true;
                Point point2 = pl.q;
                if (point2.x > point2.y) {
                    i3 = 3;
                }
                fv7Var3.setItemCount(i3);
                niVar.setItemCount(i3);
                piVar.setItemCount(i3);
                fv7Var3.getLayoutParams().height = pl.M(42.0f) * i3;
                niVar.getLayoutParams().height = pl.M(42.0f) * i3;
                piVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 3:
                ui uiVar = (ui) fv7Var;
                ti tiVar = (ti) this.d;
                fv7 fv7Var4 = (fv7) obj;
                this.b = true;
                Point point3 = pl.q;
                if (point3.x > point3.y) {
                    i3 = 3;
                }
                fv7Var4.setItemCount(i3);
                tiVar.setItemCount(i3);
                uiVar.setItemCount(i3);
                fv7Var4.getLayoutParams().height = pl.M(42.0f) * i3;
                tiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                uiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 4:
                xi xiVar = (xi) fv7Var;
                wi wiVar = (wi) this.d;
                fv7 fv7Var5 = (fv7) obj;
                this.b = true;
                Point point4 = pl.q;
                if (point4.x > point4.y) {
                    i3 = 3;
                }
                fv7Var5.setItemCount(i3);
                wiVar.setItemCount(i3);
                xiVar.setItemCount(i3);
                fv7Var5.getLayoutParams().height = pl.M(42.0f) * i3;
                wiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                xiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 5:
                cj cjVar = (cj) this.d;
                bj bjVar = (bj) obj;
                this.b = true;
                Point point5 = pl.q;
                if (point5.x > point5.y) {
                    i3 = 3;
                }
                bjVar.setItemCount(i3);
                bjVar.getLayoutParams().height = pl.M(42.0f) * i3;
                cjVar.setItemCount(i3);
                cjVar.getLayoutParams().height = pl.M(42.0f) * i3;
                fv7Var.setItemCount(i3);
                fv7Var.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 6:
                fv7 fv7Var6 = (fv7) this.d;
                fv7 fv7Var7 = (fv7) obj;
                this.b = true;
                Point point6 = pl.q;
                if (point6.x > point6.y) {
                    i3 = 3;
                }
                fv7Var7.setItemCount(i3);
                fv7Var6.setItemCount(i3);
                fv7Var.setItemCount(i3);
                fv7Var7.getLayoutParams().height = pl.M(42.0f) * i3;
                fv7Var6.getLayoutParams().height = pl.M(42.0f) * i3;
                fv7Var.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            case 7:
                kj kjVar = (kj) fv7Var;
                jj jjVar = (jj) this.d;
                fv7 fv7Var8 = (fv7) obj;
                this.b = true;
                Point point7 = pl.q;
                if (point7.x > point7.y) {
                    i3 = 3;
                }
                fv7Var8.setItemCount(i3);
                jjVar.setItemCount(i3);
                kjVar.setItemCount(i3);
                fv7Var8.getLayoutParams().height = pl.M(42.0f) * i3;
                jjVar.getLayoutParams().height = pl.M(42.0f) * i3;
                kjVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 1:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 2:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 3:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 4:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 5:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 6:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            case 7:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                super.requestLayout();
                return;
        }
    }

    public ii(Context context, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, byte b) {
        super(context);
        this.a = b;
        this.c = fv7Var;
        this.d = fv7Var2;
        this.e = fv7Var3;
        this.b = false;
    }
}
