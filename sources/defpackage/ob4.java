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
public final class ob4 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        qb4 qb4Var;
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
        er5 c;
        er5 er5Var;
        er5 c2;
        int i;
        er5 er5Var2;
        sb4 sb4Var = (sb4) view;
        sb4Var.N = z;
        Bitmap bitmap = null;
        if (qfcVar instanceof qb4) {
            qb4Var = (qb4) qfcVar;
        } else {
            qb4Var = null;
        }
        sb4Var.setHost(qb4Var);
        sb4Var.setScrimHidden(false);
        sb4Var.setAlpha(1.0f);
        sb4Var.setCollapse(0.0f);
        yq7 yq7Var = (yq7) cecVar.H;
        rb4 rb4Var = (rb4) cecVar.I;
        ImageReceiver imageReceiver = sb4Var.b;
        if (sb4Var.J == yq7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb4Var.J = yq7Var;
        sb4Var.K = rb4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = yq7Var.b;
            pc0 pc0Var = new pc0((stb) null);
            pc0Var.j(yq7Var.a, yq7Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = qe4.x(photo2.sizes, pl.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize x = qe4.x(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                er5 i2 = er5.i(photoSize, tL_sponsoredMessage.photo);
                if (x != null && x != photoSize) {
                    er5Var2 = er5.i(x, tL_sponsoredMessage.photo);
                } else {
                    er5Var2 = null;
                }
                z3 = true;
                imageReceiver.Z(i2, "48_48", er5Var2, "48_48_b", pc0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.g0(pc0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = sb4Var.c;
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
                photoSize2 = qe4.x(arrayList, pl.Z0(false), false, null, false);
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
                sb4Var.L = f;
                BitmapDrawable i7 = dr5.i(arrayList);
                TLRPC.PhotoSize x2 = qe4.x(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = er5.i(photoSize2, photo);
                } else {
                    c = er5.c(photoSize2, document);
                }
                if (x2 != null && x2 != photoSize2) {
                    if (photo != null) {
                        c2 = er5.i(x2, photo);
                    } else {
                        c2 = er5.c(x2, document);
                    }
                    er5Var = c2;
                } else {
                    er5Var = null;
                }
                imageReceiver2.Z(c, null, er5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.g0(null);
                z4 = false;
            }
            sb4Var.M = z4;
            sb4Var.R = bitmap;
        }
        TextPaint textPaint = sb4Var.e;
        if (rb4Var.d) {
            typeface = pl.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        yq7Var.getClass();
        sb4Var.a0 = new CharSequence[0];
        sb4Var.setContentDescription(rb4Var.c + ", " + yq7Var.c + ", " + yq7Var.d);
        sb4Var.p();
        sb4Var.requestLayout();
        sb4Var.invalidate();
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        if (cecVar.H == cecVar2.H && Objects.equals(cecVar.I, cecVar2.I) && cecVar.j == cecVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new sb4(context, stbVar);
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        if (cecVar.d == cecVar2.d) {
            return true;
        }
        return false;
    }
}
