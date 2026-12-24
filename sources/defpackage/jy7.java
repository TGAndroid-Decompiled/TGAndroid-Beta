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
import org.telegram.tgnet.TLRPC;
public final class jy7 implements Runnable {
    public final byte a;
    public final vy7 b;

    public jy7(vy7 vy7Var, byte b) {
        this.a = b;
        this.b = vy7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vy7 vy7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = vy7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    fc7 fc7Var = (fc7) arrayList.get(i);
                    long E0 = fc7.E0(fc7Var.k);
                    TLRPC.Message message = fc7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !qi3.B(E0) && (fc7Var.k.peer_id.channel_id == 0 || fc7Var.J4())) {
                        arrayList2.add(0, fc7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !bm.r2(false) && !hqa.A) {
                    bm.g3(new ly7(vy7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    vy7.m0.b(vy7Var.e0, null);
                    vy7Var.Z(true);
                    return;
                }
                vy7Var.R();
                return;
            case 2:
                vy7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - vy7Var.X) > 100) {
                        vy7Var.X = SystemClock.elapsedRealtime();
                        if (vy7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            vy7Var.Y = soundPool;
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
                                                    zf4.g(e, true);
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
                                                    zf4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = vy7Var.a0;
                        if (i3 == 0 && !vy7Var.c0) {
                            vy7Var.c0 = true;
                            i3 = vy7Var.Y.load(a.b, 2131624202, 1);
                            vy7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                vy7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                zf4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 4:
                vy7Var.Z(false);
                return;
            case 5:
                vy7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (vy7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            vy7Var.Y = soundPool2;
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
                                                    zf4.g(e3, true);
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
                                                    zf4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = vy7Var.Z;
                        if (i5 == 0 && !vy7Var.b0) {
                            vy7Var.b0 = true;
                            i5 = vy7Var.Y.load(a.b, 2131624199, 1);
                            vy7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                vy7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                kp6 kp6Var = vy7Var.c;
                ArrayList arrayList3 = vy7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    fc7 fc7Var2 = (fc7) arrayList3.get(i7);
                    if (fc7Var2 != null && fc7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) kp6Var.f(fc7.E0(fc7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(fc7Var2.i1());
                            if (sparseArray.size() <= 0) {
                                kp6Var.l(fc7.E0(fc7Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                en7 messagesStorage = vy7Var.getMessagesStorage();
                messagesStorage.a.b(new bl7(messagesStorage, (byte) 18));
                if (z) {
                    vy7Var.Z(false);
                    return;
                }
                return;
            case 7:
                vy7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = vy7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                vy7Var.F.b();
                en7 messagesStorage2 = vy7Var.getMessagesStorage();
                messagesStorage2.a.b(new bl7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    vy7Var.Z(false);
                    return;
                }
                return;
            case 9:
                kp6 kp6Var2 = vy7Var.h;
                vy7.m0.b(vy7Var.e0, null);
                vy7Var.n.b();
                for (int i8 = 0; i8 < kp6Var2.m(); i8++) {
                    vy7.m0.b(((Integer) kp6Var2.n(i8)).intValue(), null);
                }
                kp6Var2.b();
                return;
            case 10:
                vy7Var.S(vy7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = vy7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    uy7 uy7Var = (uy7) arrayList5.get(i9);
                    Iterator it = uy7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (uy7Var.c.isEmpty()) {
                            en7 messagesStorage3 = vy7Var.getMessagesStorage();
                            messagesStorage3.a.b(new gm7(messagesStorage3, uy7Var.a, (byte) 1));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            en7 messagesStorage4 = vy7Var.getMessagesStorage();
                            messagesStorage4.a.b(new im7(messagesStorage4, uy7Var, (byte) 4));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    vy7Var.Z(false);
                }
                vy7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = vy7Var.W;
                ArrayList arrayList6 = vy7Var.b;
                if (l21.a) {
                    zf4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    vy7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    zf4.g(e5, true);
                    return;
                }
            default:
                vy7Var.getNotificationCenter().a(vy7Var, 145);
                return;
        }
    }
}
