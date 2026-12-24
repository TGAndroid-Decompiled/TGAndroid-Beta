package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class dr6 extends jb4 {
    public TL_stories.MediaArea A0;
    public final vq6 v0;
    public boolean w0;
    public int x0;
    public int y0;
    public TLRPC.MessageMedia z0;

    public dr6(Context context, PointF pointF, int i, TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea, float f, int i2) {
        super(context, pointF);
        vq6 vq6Var = new vq6(context, f);
        this.v0 = vq6Var;
        vq6Var.setMaxWidth(i2);
        r(i, messageMedia, mediaArea);
        vq6Var.e(0, this.x0);
        addView(vq6Var, mgf.e(-2, -2, 51));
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
        String i = xyb.i(new StringBuilder(""), (int) floor, "°");
        double floor2 = Math.floor((abs - floor) * 60.0d);
        StringBuilder sb = new StringBuilder(i);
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
        String i2 = xyb.i(sb, (int) floor2, "'");
        double floor3 = Math.floor(Math.floor(floor2) * 60.0d);
        StringBuilder sb2 = new StringBuilder(i2);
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
        return xyb.i(sb2, (int) floor3, "\"");
    }

    @Override
    public final ib4 a() {
        return new cr6(this, getContext());
    }

    public int getColor() {
        return this.x0;
    }

    @Override
    public float getMaxScale() {
        return 1.5f;
    }

    @Override
    public sn9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new Object();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = getScale();
        float M = (cn.M(64.0f) / scaleX) + (scale * getMeasuredWidth());
        float scale2 = getScale();
        float M2 = (cn.M(64.0f) / scaleX) + (scale2 * getMeasuredHeight());
        float v = dg9.v(M, 2.0f, getPositionX(), scaleX);
        return new sn9(v, dg9.v(M2, 2.0f, getPositionY(), scaleX), ((M * scaleX) + v) - v, M2 * scaleX);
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

    public final void r(int i, TLRPC.MessageMedia messageMedia, TL_stories.MediaArea mediaArea) {
        String str;
        String str2;
        String str3;
        this.z0 = messageMedia;
        this.A0 = mediaArea;
        String str4 = null;
        if (messageMedia instanceof TLRPC.TL_messageMediaGeo) {
            TLRPC.GeoPoint geoPoint = messageMedia.geo;
            double d = geoPoint.lat;
            double d2 = geoPoint._long;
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
        } else if (messageMedia instanceof TLRPC.TL_messageMediaVenue) {
            String upperCase = messageMedia.title.toUpperCase();
            str4 = ((TLRPC.TL_messageMediaVenue) messageMedia).emoji;
            str = upperCase;
        } else {
            str = "";
        }
        vq6 vq6Var = this.v0;
        vq6Var.d(i, str4);
        vq6Var.setText(str);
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
