package defpackage;

import org.xmlpull.v1.XmlPullParser;
public abstract class ggg {
    public static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static defpackage.ti2 a(java.lang.String r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ggg.a(java.lang.String):ti2");
    }

    public static oh9 b(XmlPullParser xmlPullParser, String str, String str2) {
        long j;
        bv5 p = dv5.p();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (w2i.c(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String a2 = w2i.a(xmlPullParser, concat3);
                String a3 = w2i.a(xmlPullParser, concat4);
                String a4 = w2i.a(xmlPullParser, concat5);
                String a5 = w2i.a(xmlPullParser, concat6);
                if (a2 != null && a3 != null) {
                    long j2 = 0;
                    if (a4 != null) {
                        j = Long.parseLong(a4);
                    } else {
                        j = 0;
                    }
                    if (a5 != null) {
                        j2 = Long.parseLong(a5);
                    }
                    p.c(new xn7(a2, a3, j, j2));
                } else {
                    return oh9.e;
                }
            }
        } while (!w2i.b(xmlPullParser, concat2));
        return p.g();
    }
}
