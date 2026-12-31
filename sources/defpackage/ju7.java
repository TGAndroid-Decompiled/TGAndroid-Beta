package defpackage;

import android.media.SoundPool;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.a;
public final class ju7 implements Runnable {
    public final byte a;
    public final vu7 b;

    public ju7(vu7 vu7Var, byte b) {
        this.a = b;
        this.b = vu7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vu7 vu7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = vu7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    z77 z77Var = (z77) arrayList.get(i);
                    long E0 = z77.E0(z77Var.k);
                    fac facVar = z77Var.k;
                    if ((!facVar.mentioned || !(facVar.action instanceof scc)) && !nth.B(E0) && (z77Var.k.peer_id.channel_id == 0 || z77Var.N4())) {
                        arrayList2.add(0, z77Var);
                    }
                }
                if (!arrayList2.isEmpty() && !pm.r2(false) && !oia.A) {
                    pm.h3(new lu7(vu7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    vu7.p0.b(vu7Var.h0, null);
                    vu7Var.c0(true);
                    return;
                }
                vu7Var.U();
                return;
            case 2:
                vu7Var.C();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - vu7Var.a0) > 100) {
                        vu7Var.a0 = SystemClock.elapsedRealtime();
                        if (vu7Var.b0 == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            vu7Var.b0 = soundPool;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
                                @Override
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (r1) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e) {
                                                    qe4.g(e, true);
                                                    return;
                                                }
                                            }
                                            return;
                                        default:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e2) {
                                                    qe4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = vu7Var.d0;
                        if (i3 == 0 && !vu7Var.f0) {
                            vu7Var.f0 = true;
                            i3 = vu7Var.b0.load(a.b, 2131624215, 1);
                            vu7Var.d0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                vu7Var.b0.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                qe4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 4:
                vu7Var.c0(false);
                return;
            case 5:
                vu7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (vu7Var.b0 == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            vu7Var.b0 = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
                                @Override
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (r1) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e3) {
                                                    qe4.g(e3, true);
                                                    return;
                                                }
                                            }
                                            return;
                                        default:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e22) {
                                                    qe4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = vu7Var.c0;
                        if (i5 == 0 && !vu7Var.e0) {
                            vu7Var.e0 = true;
                            i5 = vu7Var.b0.load(a.b, 2131624212, 1);
                            vu7Var.c0 = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                vu7Var.b0.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                qe4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        qe4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                bm6 bm6Var = vu7Var.c;
                ArrayList arrayList3 = vu7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    z77 z77Var2 = (z77) arrayList3.get(i7);
                    if (z77Var2 != null && z77Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) bm6Var.f(z77.E0(z77Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(z77Var2.j1());
                            if (sparseArray.size() <= 0) {
                                bm6Var.l(z77.E0(z77Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                wi7 messagesStorage = vu7Var.getMessagesStorage();
                messagesStorage.a.b(new sg7(messagesStorage, (byte) 18));
                if (z) {
                    vu7Var.c0(false);
                    return;
                }
                return;
            case 7:
                vu7Var.D();
                return;
            case 8:
                ArrayList arrayList4 = vu7Var.H;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                vu7Var.I.b();
                wi7 messagesStorage2 = vu7Var.getMessagesStorage();
                messagesStorage2.a.b(new sg7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    vu7Var.c0(false);
                    return;
                }
                return;
            case 9:
                bm6 bm6Var2 = vu7Var.h;
                vu7.p0.b(vu7Var.h0, null);
                vu7Var.n.b();
                for (int i8 = 0; i8 < bm6Var2.m(); i8++) {
                    vu7.p0.b(((Integer) bm6Var2.n(i8)).intValue(), null);
                }
                bm6Var2.b();
                return;
            case 10:
                vu7Var.V(vu7Var.v());
                return;
            case 11:
                ArrayList arrayList5 = vu7Var.H;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    uu7 uu7Var = (uu7) arrayList5.get(i9);
                    Iterator it = uu7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (uu7Var.c.isEmpty()) {
                            wi7 messagesStorage3 = vu7Var.getMessagesStorage();
                            messagesStorage3.a.b(new yh7(messagesStorage3, uu7Var.a, (byte) 1));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            wi7 messagesStorage4 = vu7Var.getMessagesStorage();
                            messagesStorage4.a.b(new zf7(messagesStorage4, uu7Var, (byte) 15));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    vu7Var.c0(false);
                }
                vu7Var.h0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = vu7Var.Z;
                ArrayList arrayList6 = vu7Var.b;
                if (n21.a) {
                    qe4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    vu7Var.c0(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    qe4.g(e5, true);
                    return;
                }
            default:
                vu7Var.getNotificationCenter().a(vu7Var, 145);
                return;
        }
    }
}
