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
public final class cd4 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        ed4 ed4Var;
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
        yt5 c;
        yt5 yt5Var;
        yt5 c2;
        int i;
        yt5 yt5Var2;
        gd4 gd4Var = (gd4) view;
        gd4Var.Q = z;
        Bitmap bitmap = null;
        if (t4fVar instanceof ed4) {
            ed4Var = (ed4) t4fVar;
        } else {
            ed4Var = null;
        }
        gd4Var.setHost(ed4Var);
        gd4Var.setScrimHidden(false);
        gd4Var.setAlpha(1.0f);
        gd4Var.setCollapse(0.0f);
        tt7 tt7Var = (tt7) d3fVar.H;
        fd4 fd4Var = (fd4) d3fVar.I;
        ImageReceiver imageReceiver = gd4Var.b;
        if (gd4Var.M == tt7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        gd4Var.M = tt7Var;
        gd4Var.N = fd4Var;
        if (!z2) {
            bpc bpcVar = tt7Var.b;
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.j(tt7Var.a, tt7Var.c, null, null);
            TLRPC.Photo photo2 = bpcVar.photo;
            if (photo2 != null) {
                photoSize = og4.y(photo2.sizes, nm.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize y = og4.y(bpcVar.photo.sizes, 40, false, null, false);
                yt5 i2 = yt5.i(photoSize, bpcVar.photo);
                if (y != null && y != photoSize) {
                    yt5Var2 = yt5.i(y, bpcVar.photo);
                } else {
                    yt5Var2 = null;
                }
                z3 = true;
                imageReceiver.X(i2, "48_48", yt5Var2, "48_48_b", sd0Var, 0L, null, bpcVar, 0);
            } else {
                z3 = true;
                imageReceiver.e0(sd0Var);
            }
            TLRPC.MessageMedia messageMedia = bpcVar.media;
            ImageReceiver imageReceiver2 = gd4Var.c;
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
                photoSize2 = og4.y(arrayList, nm.b1(false), false, null, false);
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
                gd4Var.O = f;
                BitmapDrawable i7 = xt5.i(arrayList);
                TLRPC.PhotoSize y2 = og4.y(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = yt5.i(photoSize2, photo);
                } else {
                    c = yt5.c(photoSize2, document);
                }
                if (y2 != null && y2 != photoSize2) {
                    if (photo != null) {
                        c2 = yt5.i(y2, photo);
                    } else {
                        c2 = yt5.c(y2, document);
                    }
                    yt5Var = c2;
                } else {
                    yt5Var = null;
                }
                imageReceiver2.X(c, null, yt5Var, "b", i7, 0L, null, bpcVar, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.e0(null);
                z4 = false;
            }
            gd4Var.P = z4;
            gd4Var.U = bitmap;
        }
        TextPaint textPaint = gd4Var.e;
        if (fd4Var.d) {
            typeface = nm.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        tt7Var.getClass();
        gd4Var.d0 = new CharSequence[0];
        gd4Var.setContentDescription(fd4Var.c + ", " + tt7Var.c + ", " + tt7Var.d);
        gd4Var.p();
        gd4Var.requestLayout();
        gd4Var.invalidate();
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.H == d3fVar2.H && Objects.equals(d3fVar.I, d3fVar2.I) && d3fVar.j == d3fVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new gd4(context, wieVar);
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.d == d3fVar2.d) {
            return true;
        }
        return false;
    }
}
