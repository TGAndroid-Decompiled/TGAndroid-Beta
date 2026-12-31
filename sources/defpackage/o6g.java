package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
public final class o6g extends TLObject {
    public static final int i = 0;
    public String a;
    public m8c b;
    public ArrayList c;
    public int d;
    public String e;
    public boolean f;

    public static o6g a(double d, double d2, long j, int i2, int i3, int i4, int i5) {
        ?? tLObject = new TLObject();
        ?? tLObject2 = new TLObject();
        tLObject.b = tLObject2;
        b2c b2cVar = new b2c((byte) 0);
        tLObject2.geo_point = b2cVar;
        tLObject2.access_hash = j;
        b2cVar.lat = d;
        b2cVar._long = d2;
        tLObject2.w = i2;
        tLObject2.h = i3;
        tLObject2.zoom = i4;
        tLObject2.scale = i5;
        tLObject.e = "image/png";
        tLObject.a = String.format(Locale.US, "maps_%.6f_%.6f_%d_%d_%d_%d.png", Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        tLObject.c = new ArrayList();
        return tLObject;
    }

    public static o6g b(lyb lybVar, int i2, int i3, int i4, int i5) {
        return a(lybVar.lat, lybVar._long, lybVar.access_hash, i2, i3, i4, i5);
    }

    public static o6g c(ocd ocdVar) {
        if (ocdVar instanceof pcd) {
            ?? tLObject = new TLObject();
            pcd pcdVar = (pcd) ocdVar;
            ?? tLObject2 = new TLObject();
            tLObject.b = tLObject2;
            String str = ocdVar.url;
            tLObject.a = str;
            tLObject2.url = str;
            tLObject2.access_hash = pcdVar.access_hash;
            tLObject.d = pcdVar.size;
            tLObject.e = pcdVar.mime_type;
            tLObject.c = pcdVar.attributes;
            return tLObject;
        } else if (ocdVar instanceof qcd) {
            ?? tLObject3 = new TLObject();
            qcd qcdVar = (qcd) ocdVar;
            ?? tLObject4 = new TLObject();
            tLObject3.b = tLObject4;
            String str2 = ocdVar.url;
            tLObject3.a = str2;
            tLObject4.url = str2;
            tLObject4.access_hash = qcdVar.access_hash;
            tLObject3.d = qcdVar.size;
            tLObject3.e = qcdVar.mime_type;
            tLObject3.c = qcdVar.attributes;
            tLObject3.f = true;
            return tLObject3;
        } else {
            return null;
        }
    }
}
