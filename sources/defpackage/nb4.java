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
public final class nb4 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        pb4 pb4Var;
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
        lr5 c;
        lr5 lr5Var;
        lr5 c2;
        int i;
        lr5 lr5Var2;
        rb4 rb4Var = (rb4) view;
        rb4Var.N = z;
        Bitmap bitmap = null;
        if (fhcVar instanceof pb4) {
            pb4Var = (pb4) fhcVar;
        } else {
            pb4Var = null;
        }
        rb4Var.setHost(pb4Var);
        rb4Var.setScrimHidden(false);
        rb4Var.setAlpha(1.0f);
        rb4Var.setCollapse(0.0f);
        mr7 mr7Var = (mr7) rfcVar.H;
        qb4 qb4Var = (qb4) rfcVar.I;
        ImageReceiver imageReceiver = rb4Var.b;
        if (rb4Var.J == mr7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        rb4Var.J = mr7Var;
        rb4Var.K = qb4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = mr7Var.b;
            pc0 pc0Var = new pc0((hvb) null);
            pc0Var.j(mr7Var.a, mr7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = ze4.x(photo2.sizes, pl.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = ze4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                lr5 i2 = lr5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    lr5Var2 = lr5.i(x, tL_sponsoredMessage.photo);
                } else {
                    lr5Var2 = null;
                }
                z3 = true;
                imageReceiver.Z(i2, "48_48", lr5Var2, "48_48_b", pc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.g0(pc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = rb4Var.c;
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
                photoSize2 = ze4.x(arrayList, pl.Z0(false), false, null, false);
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
                rb4Var.L = f;
                BitmapDrawable i7 = kr5.i(arrayList);
                TLRPC.PhotoSize x2 = ze4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = lr5.i(photoSize2, photo);
                } else {
                    c = lr5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = lr5.i(x2, photo);
                    } else {
                        c2 = lr5.c(x2, document);
                    }
                    lr5Var = c2;
                } else {
                    lr5Var = null;
                }
                imageReceiver2.Z(c, null, lr5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.g0(null);
                z4 = false;
            }
            rb4Var.M = z4;
            rb4Var.R = bitmap;
        }
        TextPaint textPaint = rb4Var.e;
        if (qb4Var.d) {
            typeface = pl.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        mr7Var.getClass();
        rb4Var.a0 = new CharSequence[0];
        rb4Var.setContentDescription(qb4Var.c + ", " + mr7Var.c + ", " + mr7Var.d);
        rb4Var.p();
        rb4Var.requestLayout();
        rb4Var.invalidate();
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.H == rfcVar2.H && Objects.equals(rfcVar.I, rfcVar2.I) && rfcVar.j == rfcVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new rb4(context, hvbVar);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d) {
            return true;
        }
        return false;
    }
}
