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
public final class cb4 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        eb4 eb4Var;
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
        tq5 d;
        tq5 tq5Var;
        tq5 d2;
        int i;
        tq5 tq5Var2;
        gb4 gb4Var = (gb4) view;
        gb4Var.Q = z;
        Bitmap bitmap = null;
        if (pgfVar instanceof eb4) {
            eb4Var = (eb4) pgfVar;
        } else {
            eb4Var = null;
        }
        gb4Var.setHost(eb4Var);
        gb4Var.setScrimHidden(false);
        gb4Var.setAlpha(1.0f);
        gb4Var.setCollapse(0.0f);
        sq7 sq7Var = (sq7) affVar.H;
        fb4 fb4Var = (fb4) affVar.I;
        ImageReceiver imageReceiver = gb4Var.b;
        if (gb4Var.M == sq7Var) {
            z2 = true;
        } else {
            z2 = false;
        }
        gb4Var.M = sq7Var;
        gb4Var.N = fb4Var;
        if (!z2) {
            cwc cwcVar = sq7Var.b;
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.j(sq7Var.a, sq7Var.c, null, null);
            TLRPC.Photo photo2 = cwcVar.photo;
            if (photo2 != null) {
                photoSize = le4.y(photo2.sizes, pm.M(48.0f), true, null, true);
            } else {
                photoSize = null;
            }
            if (photoSize != null) {
                TLRPC.PhotoSize y = le4.y(cwcVar.photo.sizes, 40, false, null, false);
                tq5 j = tq5.j(photoSize, cwcVar.photo);
                if (y != null && y != photoSize) {
                    tq5Var2 = tq5.j(y, cwcVar.photo);
                } else {
                    tq5Var2 = null;
                }
                z3 = true;
                imageReceiver.X(j, "48_48", tq5Var2, "48_48_b", nd0Var, 0L, null, cwcVar, 0);
            } else {
                z3 = true;
                imageReceiver.e0(nd0Var);
            }
            mfc mfcVar = cwcVar.media;
            ImageReceiver imageReceiver2 = gb4Var.c;
            if (mfcVar != null) {
                photo = mfcVar.photo;
                document = mfcVar.document;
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
                photoSize2 = le4.y(arrayList, pm.b1(false), false, null, false);
            } else {
                photoSize2 = null;
            }
            if (photoSize2 != null && !(photoSize2 instanceof TLRPC.TL_photoStrippedSize)) {
                int i2 = photoSize2.w;
                int i3 = photoSize2.h;
                if (document != null) {
                    ArrayList<jvb> arrayList2 = document.attributes;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        jvb jvbVar = arrayList2.get(i4);
                        i4++;
                        jvb jvbVar2 = jvbVar;
                        if ((jvbVar2 instanceof qvb) || (jvbVar2 instanceof ovb)) {
                            int i5 = jvbVar2.w;
                            if (i5 > 0 && (i = jvbVar2.h) > 0) {
                                i3 = i;
                                i2 = i5;
                            }
                        }
                    }
                }
                if (i2 > 0 && i3 > 0) {
                    f = i2 / i3;
                } else {
                    f = 1.5f;
                }
                gb4Var.O = f;
                BitmapDrawable i6 = sq5.i(arrayList);
                TLRPC.PhotoSize y2 = le4.y(arrayList, 40, false, null, false);
                if (photo != null) {
                    d = tq5.j(photoSize2, photo);
                } else {
                    d = tq5.d(photoSize2, document);
                }
                if (y2 != null && y2 != photoSize2) {
                    if (photo != null) {
                        d2 = tq5.j(y2, photo);
                    } else {
                        d2 = tq5.d(y2, document);
                    }
                    tq5Var = d2;
                } else {
                    tq5Var = null;
                }
                imageReceiver2.X(d, null, tq5Var, "b", i6, 0L, null, cwcVar, 0);
                z4 = z3;
                bitmap = null;
            } else {
                imageReceiver2.e0(null);
                z4 = false;
            }
            gb4Var.P = z4;
            gb4Var.U = bitmap;
        }
        TextPaint textPaint = gb4Var.e;
        if (fb4Var.d) {
            typeface = pm.o();
        } else {
            typeface = Typeface.DEFAULT;
        }
        textPaint.setTypeface(typeface);
        sq7Var.getClass();
        gb4Var.d0 = new CharSequence[0];
        gb4Var.setContentDescription(fb4Var.c + ", " + sq7Var.c + ", " + sq7Var.d);
        gb4Var.p();
        gb4Var.requestLayout();
        gb4Var.invalidate();
    }

    @Override
    public final boolean c(aff affVar, aff affVar2) {
        if (affVar.H == affVar2.H && Objects.equals(affVar.I, affVar2.I) && affVar.j == affVar2.j) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new gb4(context, wueVar);
    }

    @Override
    public final boolean e(aff affVar, aff affVar2) {
        if (affVar.d == affVar2.d) {
            return true;
        }
        return false;
    }
}
