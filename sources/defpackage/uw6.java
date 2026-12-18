package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
public abstract class uw6 {
    public static final ExecutorService a = Executors.newFixedThreadPool(4);

    public static Bitmap a(eac eacVar, double d, double d2, int i, int i2) {
        final eac eacVar2 = eacVar;
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(eacVar2.d());
        float pow = (float) Math.pow(2.0d, 0.0d);
        int i3 = eacVar2.d;
        double sin = Math.sin(Math.toRadians(Math.max(-85.0511d, Math.min(85.0511d, d))));
        double d3 = i3 * pow;
        double d4 = 32768.0d * d3;
        double d5 = i;
        double d6 = (d5 / 2.0d) - (((d2 + 180.0d) / 360.0d) * d4);
        double d7 = i2;
        double log = (d7 / 2.0d) - ((0.5d - (Math.log((sin + 1.0d) / (1.0d - sin)) / 12.566370614359172d)) * d4);
        int floor = (int) Math.floor((-d6) / d3);
        int floor2 = (int) Math.floor((d5 - d6) / d3);
        int max = Math.max(0, (int) Math.floor((-log) / d3));
        int min = Math.min(32767, (int) Math.floor((d7 - log) / d3));
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (final int i4 = max; i4 <= min; i4++) {
            int i5 = floor;
            while (i5 <= floor2) {
                int i6 = max;
                final int i7 = ((i5 % 32768) + 32768) % 32768;
                int i8 = i5;
                double d8 = d6;
                if (hashSet.add(Long.valueOf(((i7 >> 1) << 32) | (i4 >> 1)))) {
                    arrayList.add(a.submit(new Callable() {
                        @Override
                        public final Object call() {
                            eac eacVar3 = eac.this;
                            cac cacVar = new cac(eacVar3, r2, i7, i4);
                            eacVar3.h(cacVar.e, cacVar.f, cacVar.g);
                            return null;
                        }
                    }));
                }
                i5 = i8 + 1;
                max = i6;
                d6 = d8;
            }
        }
        int i9 = max;
        double d9 = d6;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            try {
                ((Future) obj).get();
            } catch (Exception e) {
                throw new IOException(e);
            }
        }
        int[] iArr = {floor >> 1, i9 >> 1, floor2 >> 1, min >> 1};
        int i11 = i9;
        while (i11 <= min) {
            int i12 = floor;
            while (i12 <= floor2) {
                canvas.save();
                canvas.translate((float) ((i12 * d3) + d9), (float) ((i11 * d3) + log));
                canvas.scale(pow, pow);
                long nanoTime = System.nanoTime();
                cac cacVar = new cac(eacVar2, 15, ((i12 % 32768) + 32768) % 32768, i11);
                int i13 = min;
                cacVar.j = eacVar2.h(cacVar.e, cacVar.f, cacVar.g);
                long nanoTime2 = System.nanoTime();
                canvas.save();
                canvas.clipRect(0, 0, i3, i3);
                Canvas canvas2 = canvas;
                eacVar2.b(canvas2, cacVar, nanoTime, nanoTime2, iArr);
                canvas2.restore();
                canvas2.restore();
                i12++;
                eacVar2 = eacVar;
                canvas = canvas2;
                floor2 = floor2;
                min = i13;
                pow = pow;
            }
            i11++;
            eacVar2 = eacVar;
            min = min;
            pow = pow;
        }
        return createBitmap;
    }
}
