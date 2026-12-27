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
public final class vg4 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        xg4 xg4Var;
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
        oz5 c;
        oz5 oz5Var;
        oz5 c2;
        int i;
        oz5 oz5Var2;
        zg4 zg4Var = (zg4) view;
        zg4Var.Q = z;
        Bitmap bitmap = null;
        if (ceeVar instanceof xg4) {
            xg4Var = (xg4) ceeVar;
        } else {
            xg4Var = null;
        }
        zg4Var.setHost(xg4Var);
        zg4Var.setScrimHidden(false);
        zg4Var.setAlpha(1.0f);
        zg4Var.setCollapse(0.0f);
        z08 z08Var = (z08) lceVar.H;
        yg4 yg4Var = (yg4) lceVar.I;
        ImageReceiver imageReceiver = zg4Var.b;
        if (zg4Var.M == z08Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        zg4Var.M = z08Var;
        zg4Var.N = yg4Var;
        if (!z2) {
            TLRPC.TL_sponsoredMessage tL_sponsoredMessage = z08Var.b;
            je0 je0Var = new je0((krd) null);
            je0Var.j(z08Var.a, z08Var.c, null, null);
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                photoSize = hk4.y(photo2.sizes, an.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize y = hk4.y(tL_sponsoredMessage.photo.sizes, 40, false, null, false);
                oz5 i2 = oz5.i(photoSize, tL_sponsoredMessage.photo);
                if (y != null && y != photoSize) {
                    oz5Var2 = oz5.i(y, tL_sponsoredMessage.photo);
                } else {
                    oz5Var2 = null;
                }
                z3 = true;
                imageReceiver.Y(i2, "48_48", oz5Var2, "48_48_b", je0Var, 0L, null, tL_sponsoredMessage, 0);
            } else {
                z3 = true;
                imageReceiver.f0(je0Var);
            }
            TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
            ImageReceiver imageReceiver2 = zg4Var.c;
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
                photoSize2 = hk4.y(arrayList, an.b1(false), false, null, false);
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
                zg4Var.O = f;
                BitmapDrawable i7 = nz5.i(arrayList);
                TLRPC.PhotoSize y2 = hk4.y(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = oz5.i(photoSize2, photo);
                } else {
                    c = oz5.c(photoSize2, document);
                }
                if (y2 != null && y2 != photoSize2) {
                    if (photo != null) {
                        c2 = oz5.i(y2, photo);
                    } else {
                        c2 = oz5.c(y2, document);
                    }
                    oz5Var = c2;
                } else {
                    oz5Var = null;
                }
                imageReceiver2.Y(c, null, oz5Var, "b", i7, 0L, null, tL_sponsoredMessage, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.f0(null);
                z4 = false;
            }
            zg4Var.P = z4;
            zg4Var.U = bitmap;
        }
        TextPaint textPaint = zg4Var.e;
        if (yg4Var.d) {
            typeface = an.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        z08Var.getClass();
        zg4Var.d0 = new CharSequence[0];
        zg4Var.setContentDescription(yg4Var.c + ", " + z08Var.c + ", " + z08Var.d);
        zg4Var.p();
        zg4Var.requestLayout();
        zg4Var.invalidate();
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.H == lceVar2.H && Objects.equals(lceVar.I, lceVar2.I) && lceVar.j == lceVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new zg4(context, krdVar);
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.d == lceVar2.d) {
            return true;
        }
        return false;
    }
}
