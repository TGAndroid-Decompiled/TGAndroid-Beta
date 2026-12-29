package defpackage;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.widget.TextView;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ExternalActionActivity;
public final class am0 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public am0(fm0 fm0Var, AtomicBoolean atomicBoolean, Bitmap bitmap, xu5 xu5Var, int i, RandomAccessFile randomAccessFile, ArrayList arrayList, CountDownLatch countDownLatch) {
        this.a = (byte) 0;
        this.c = fm0Var;
        this.d = atomicBoolean;
        this.e = bitmap;
        this.f = xu5Var;
        this.b = i;
        this.h = randomAccessFile;
        this.n = arrayList;
        this.r = countDownLatch;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.am0.run():void");
    }

    public am0(int i, Object obj, Serializable serializable, Dialog dialog, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = serializable;
        this.e = dialog;
        this.f = obj2;
        this.h = obj3;
        this.n = obj4;
        this.r = obj5;
    }

    public am0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
        this.n = obj6;
        this.r = obj7;
    }

    public am0(ExternalActionActivity externalActionActivity, ze zeVar, TLObject tLObject, int i, r5d r5dVar, gnd gndVar, String str, String str2) {
        this.a = (byte) 1;
        this.c = externalActionActivity;
        this.d = zeVar;
        this.e = tLObject;
        this.b = i;
        this.f = r5dVar;
        this.h = gndVar;
        this.n = str;
        this.r = str2;
    }

    public am0(Runnable[] runnableArr, TextView[] textViewArr, int i, ule uleVar, TL_wallet.walletTransaction wallettransaction, String[] strArr, boolean[] zArr, byte[] bArr) {
        this.a = (byte) 6;
        this.c = runnableArr;
        this.d = textViewArr;
        this.b = i;
        this.e = uleVar;
        this.f = wallettransaction;
        this.h = strArr;
        this.n = zArr;
        this.r = bArr;
    }
}
