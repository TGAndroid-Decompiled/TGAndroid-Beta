package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextPaint;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class kc4 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        mc4 mc4Var;
        boolean z2;
        Typeface typeface;
        TLRPC.PhotoSize photoSize;
        boolean z3;
        TLRPC.Document document;
        TLRPC.Photo photo;
        ArrayList<TLRPC.PhotoSize> arrayList;
        TLRPC.PhotoSize photoSize2;
        boolean z4;
        float f;
        st5 c;
        st5 st5Var;
        st5 c2;
        int i;
        st5 st5Var2;
        oc4 oc4Var = (oc4) view;
        oc4Var.N = z;
        Bitmap bitmap = null;
        if (wjcVar instanceof mc4) {
            mc4Var = (mc4) wjcVar;
        } else {
            mc4Var = null;
        }
        oc4Var.setHost(mc4Var);
        oc4Var.setScrimHidden(false);
        oc4Var.setAlpha(1.0f);
        oc4Var.setCollapse(0.0f);
        nt7 nt7Var = (nt7) gicVar.H;
        nc4 nc4Var = (nc4) gicVar.I;
        ImageReceiver imageReceiver = oc4Var.b;
        if (oc4Var.J == nt7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        oc4Var.J = nt7Var;
        oc4Var.K = nc4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = nt7Var.b;
            ad0 ad0Var = new ad0((yxb) null);
            ad0Var.j(nt7Var.a, nt7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = wf4.x(photo2.sizes, bm.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = wf4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                st5 i2 = st5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    st5Var2 = st5.i(x, tL_sponsoredMessage.photo);
                } else {
                    st5Var2 = null;
                }
                z3 = true;
                imageReceiver.Z(i2, "48_48", st5Var2, "48_48_b", ad0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.g0(ad0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = oc4Var.c;
            if (messageMedia != null) {
                photo = messageMedia.photo;
                document = messageMedia.document;
            } else {
                document = null;
                photo = null;
            }
            if (photo != null) {
                arrayList = photo.sizes;
            } else if (document != null) {
                arrayList = document.thumbs;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                photoSize2 = wf4.x(arrayList, bm.a1(false), false, null, false);
            } else {
                photoSize2 = null;
            }
            if (photoSize2 != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                int i3 = photoSize2.w;
                int i4 = photoSize2.h;
                if (document != null) {
                    ArrayList<TLRPC.DocumentAttribute> arrayList2 = document.attributes;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TLRPC.DocumentAttribute documentAttribute = arrayList2.get(i5);
                        i5++;
                        TLRPC.DocumentAttribute documentAttribute2 = documentAttribute;
                        if ((documentAttribute2 instanceof TLRPC.TL_documentAttributeVideo) || (documentAttribute2 instanceof TLRPC.TL_documentAttributeImageSize)) {
                            int i6 = documentAttribute2.w;
                            if (i6 > 0 && (i = documentAttribute2.h) > 0) {
                                i4 = i;
                                i3 = i6;
                            }
                        }
                    }
                }
                if (i3 > 0 && i4 > 0) {
                    f = i3 / i4;
                } else {
                    f = 1.5f;
                }
                oc4Var.L = f;
                BitmapDrawable i7 = rt5.i(arrayList);
                TLRPC.PhotoSize x2 = wf4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = st5.i(photoSize2, photo);
                } else {
                    c = st5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = st5.i(x2, photo);
                    } else {
                        c2 = st5.c(x2, document);
                    }
                    st5Var = c2;
                } else {
                    st5Var = null;
                }
                imageReceiver2.Z(c, null, st5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.g0(null);
                z4 = false;
            }
            oc4Var.M = z4;
            oc4Var.R = bitmap;
        }
        TextPaint textPaint = oc4Var.e;
        if (nc4Var.d) {
            typeface = bm.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        nt7Var.getClass();
        oc4Var.a0 = new CharSequence[0];
        oc4Var.setContentDescription(nc4Var.c + ", " + nt7Var.c + ", " + nt7Var.d);
        oc4Var.p();
        oc4Var.requestLayout();
        oc4Var.invalidate();
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (gicVar.H == gicVar2.H && Objects.equals(gicVar.I, gicVar2.I) && gicVar.j == gicVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new oc4(context, yxbVar);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.d == gicVar2.d) {
            return true;
        }
        return false;
    }
}
