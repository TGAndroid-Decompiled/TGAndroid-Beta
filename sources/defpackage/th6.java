package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
public final class th6 extends p54 {
    public r9c A0;
    public final lh6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public mfc z0;

    public th6(Context context, PointF pointF, int i, mfc mfcVar, r9c r9cVar, float f, int i2) {
        super(context, pointF);
        lh6 lh6Var = new lh6(context, f);
        this.v0 = lh6Var;
        lh6Var.setMaxWidth(i2);
        r(i, mfcVar, r9cVar);
        lh6Var.e(0, this.x0);
        addView(lh6Var, g2i.e(-2, -2, 51));
        setClipChildren(false);
        setClipToPadding(false);
        k();
    }

    public static String q(double d) {
        String str;
        String str2;
        String str3;
        double abs = Math.abs(d);
        double floor = Math.floor(abs);
        String str4 = "";
        String l = loa.l(new StringBuilder(""), (int) floor, "°");
        double floor2 = Math.floor((abs - floor) * 60.0d);
        StringBuilder sb = new StringBuilder(l);
        if (floor2 > 0.0d) {
            str = "";
        } else {
            str = "0";
        }
        sb.append(str);
        if (floor2 >= 10.0d) {
            str2 = "";
        } else {
            str2 = "0";
        }
        sb.append(str2);
        String l2 = loa.l(sb, (int) floor2, "'");
        double floor3 = Math.floor(Math.floor(floor2) * 60.0d);
        StringBuilder sb2 = new StringBuilder(l2);
        if (floor3 > 0.0d) {
            str3 = "";
        } else {
            str3 = "0";
        }
        sb2.append(str3);
        if (floor3 < 10.0d) {
            str4 = "0";
        }
        sb2.append(str4);
        return loa.l(sb2, (int) floor3, "\"");
    }

    @Override
    public final o54 a() {
        return new sh6(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override
    public float getMaxScale() {
        return 1.5f;
    }

    @Override
    public pa9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (pm.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float scale2 = getScale();
        float M2 = (pm.M(64.0f) / scaleX) + (scale2 * getMeasuredHeight());
        float g = loa.g(M, 2.0f, getPositionX(), scaleX);
        return new pa9(g, loa.g(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + g) - g, M2 * scaleX);
    }

    @Override
    public float getStickyPaddingBottom() {
        return this.v0.N;
    }

    @Override
    public float getStickyPaddingLeft() {
        return this.v0.M;
    }

    @Override
    public float getStickyPaddingRight() {
        return this.v0.M;
    }

    @Override
    public float getStickyPaddingTop() {
        return this.v0.N;
    }

    public int getType() {
        return this.y0;
    }

    public int getTypesCount() {
        return this.v0.getTypesCount() - (!this.w0 ? 1 : 0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        k();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        k();
    }

    public final void r(int i, mfc mfcVar, r9c r9cVar) {
        String str;
        String str2;
        String str3;
        this.z0 = mfcVar;
        this.A0 = r9cVar;
        String str4 = null;
        if (mfcVar instanceof xfc) {
            lyb lybVar = mfcVar.geo;
            double d = lybVar.lat;
            double d2 = lybVar._long;
            StringBuilder sb = new StringBuilder(q(d));
            if (d > 0.0d) {
                str2 = "N";
            } else {
                str2 = "S";
            }
            sb.append(str2);
            sb.append(" ");
            sb.append(q(d2));
            if (d2 > 0.0d) {
                str3 = "E";
            } else {
                str3 = "W";
            }
            sb.append(str3);
            str = sb.toString();
        } else if (mfcVar instanceof mgc) {
            String upperCase = mfcVar.title.toUpperCase();
            str4 = ((mgc) mfcVar).emoji;
            str = upperCase;
        } else {
            str = "";
        }
        lh6 lh6Var = this.v0;
        lh6Var.d(i, str4);
        lh6Var.setText(str);
        m();
    }

    public void setColor(int i) {
        this.w0 = true;
        this.x0 = i;
    }

    public void setMaxWidth(int i) {
        this.v0.setMaxWidth(i);
    }

    public void setType(int i) {
        this.y0 = i;
        this.v0.e(i, this.x0);
    }
}
