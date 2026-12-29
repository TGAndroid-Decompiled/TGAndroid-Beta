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
public final class dd4 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        fd4 fd4Var;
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
        au5 c;
        au5 au5Var;
        au5 c2;
        int i;
        au5 au5Var2;
        hd4 hd4Var = (hd4) view;
        hd4Var.Q = z;
        Bitmap bitmap = null;
        if (l8fVar instanceof fd4) {
            fd4Var = (fd4) l8fVar;
        } else {
            fd4Var = null;
        }
        hd4Var.setHost(fd4Var);
        hd4Var.setScrimHidden(false);
        hd4Var.setAlpha(1.0f);
        hd4Var.setCollapse(0.0f);
        yu7 yu7Var = (yu7) v6fVar.H;
        gd4 gd4Var = (gd4) v6fVar.I;
        ImageReceiver imageReceiver = hd4Var.b;
        if (hd4Var.M == yu7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        hd4Var.M = yu7Var;
        hd4Var.N = gd4Var;
        if (!z2) {
            trc trcVar = yu7Var.b;
            sd0 sd0Var = new sd0((ule) null);
            sd0Var.j(yu7Var.a, yu7Var.c, null, null);
            TLRPC.Photo photo2 = trcVar.photo;
            if (photo2 != null) {
                photoSize = pg4.y(photo2.sizes, nm.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize y = pg4.y(trcVar.photo.sizes, 40, false, null, false);
                au5 i2 = au5.i(photoSize, trcVar.photo);
                if (y != null && y != photoSize) {
                    au5Var2 = au5.i(y, trcVar.photo);
                } else {
                    au5Var2 = null;
                }
                z3 = true;
                imageReceiver.X(i2, "48_48", au5Var2, "48_48_b", sd0Var, 0L, null, trcVar, 0);
            } else {
                z3 = true;
                imageReceiver.e0(sd0Var);
            }
            TLRPC.MessageMedia messageMedia = trcVar.media;
            ImageReceiver imageReceiver2 = hd4Var.c;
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
                photoSize2 = pg4.y(arrayList, nm.b1(false), false, null, false);
            } else {
                photoSize2 = null;
            }
            if (photoSize2 != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                int i3 = photoSize2.w;
                int i4 = photoSize2.h;
                if (document != null) {
                    ArrayList<u0c> arrayList2 = document.attributes;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        u0c u0cVar = arrayList2.get(i5);
                        i5++;
                        u0c u0cVar2 = u0cVar;
                        if ((u0cVar2 instanceof b1c) || (u0cVar2 instanceof z0c)) {
                            int i6 = u0cVar2.w;
                            if (i6 > 0 && (i = u0cVar2.h) > 0) {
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
                hd4Var.O = f;
                BitmapDrawable i7 = zt5.i(arrayList);
                TLRPC.PhotoSize y2 = pg4.y(arrayList, 40, false, null, false);
                if (photo != null) {
                    c = au5.i(photoSize2, photo);
                } else {
                    c = au5.c(photoSize2, document);
                }
                if (y2 != null && y2 != photoSize2) {
                    if (photo != null) {
                        c2 = au5.i(y2, photo);
                    } else {
                        c2 = au5.c(y2, document);
                    }
                    au5Var = c2;
                } else {
                    au5Var = null;
                }
                imageReceiver2.X(c, null, au5Var, "b", i7, 0L, null, trcVar, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.e0(null);
                z4 = false;
            }
            hd4Var.P = z4;
            hd4Var.U = bitmap;
        }
        TextPaint textPaint = hd4Var.e;
        if (gd4Var.d) {
            typeface = nm.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        yu7Var.getClass();
        hd4Var.d0 = new CharSequence[0];
        hd4Var.setContentDescription(gd4Var.c + ", " + yu7Var.c + ", " + yu7Var.d);
        hd4Var.p();
        hd4Var.requestLayout();
        hd4Var.invalidate();
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.H == v6fVar2.H && Objects.equals(v6fVar.I, v6fVar2.I) && v6fVar.j == v6fVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new hd4(context, uleVar);
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.d == v6fVar2.d) {
            return true;
        }
        return false;
    }
}
