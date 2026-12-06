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
public final class rb4 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        tb4 tb4Var;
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
        sr5 c;
        sr5 sr5Var;
        sr5 c2;
        int i;
        sr5 sr5Var2;
        vb4 vb4Var = (vb4) view;
        vb4Var.N = z;
        Bitmap bitmap = null;
        if (mhcVar instanceof tb4) {
            tb4Var = (tb4) mhcVar;
        } else {
            tb4Var = null;
        }
        vb4Var.setHost(tb4Var);
        vb4Var.setScrimHidden(false);
        vb4Var.setAlpha(1.0f);
        vb4Var.setCollapse(0.0f);
        sr7 sr7Var = (sr7) yfcVar.H;
        ub4 ub4Var = (ub4) yfcVar.I;
        ImageReceiver imageReceiver = vb4Var.b;
        if (vb4Var.J == sr7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        vb4Var.J = sr7Var;
        vb4Var.K = ub4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = sr7Var.b;
            uc0 uc0Var = new uc0((nvb) null);
            uc0Var.j(sr7Var.a, sr7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = df4.x(photo2.sizes, ul.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = df4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                sr5 i2 = sr5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    sr5Var2 = sr5.i(x, tL_sponsoredMessage.photo);
                } else {
                    sr5Var2 = null;
                }
                z3 = true;
                imageReceiver.Z(i2, "48_48", sr5Var2, "48_48_b", uc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.g0(uc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = vb4Var.c;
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
                photoSize2 = df4.x(arrayList, ul.Z0(false), false, null, false);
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
                vb4Var.L = f;
                BitmapDrawable i7 = rr5.i(arrayList);
                TLRPC.PhotoSize x2 = df4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = sr5.i(photoSize2, photo);
                } else {
                    c = sr5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = sr5.i(x2, photo);
                    } else {
                        c2 = sr5.c(x2, document);
                    }
                    sr5Var = c2;
                } else {
                    sr5Var = null;
                }
                imageReceiver2.Z(c, null, sr5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.g0(null);
                z4 = false;
            }
            vb4Var.M = z4;
            vb4Var.R = bitmap;
        }
        TextPaint textPaint = vb4Var.e;
        if (ub4Var.d) {
            typeface = ul.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        sr7Var.getClass();
        vb4Var.a0 = new CharSequence[0];
        vb4Var.setContentDescription(ub4Var.c + ", " + sr7Var.c + ", " + sr7Var.d);
        vb4Var.p();
        vb4Var.requestLayout();
        vb4Var.invalidate();
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.H == yfcVar2.H && Objects.equals(yfcVar.I, yfcVar2.I) && yfcVar.j == yfcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new vb4(context, nvbVar);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d) {
            return true;
        }
        return false;
    }
}
