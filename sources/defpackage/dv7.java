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
public final class dv7 implements Runnable {
    public final byte a;
    public final qv7 b;

    public dv7(qv7 qv7Var, byte b) {
        this.a = b;
        this.b = qv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qv7 qv7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = qv7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    e97 e97Var = (e97) arrayList.get(i);
                    long B0 = e97.B0(e97Var.k);
                    TLRPC.Message message = e97Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !uh3.B(B0) && (e97Var.k.peer_id.channel_id == 0 || e97Var.A4())) {
                        arrayList2.add(0, e97Var);
                    }
                }
                if (!arrayList2.isEmpty() && !pl.p2(false) && !tla.A) {
                    pl.e3(new fv7(qv7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    qv7.m0.b(qv7Var.e0, null);
                    qv7Var.Z(true);
                    return;
                }
                qv7Var.R();
                return;
            case 2:
                qv7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - qv7Var.X) > 100) {
                        qv7Var.X = SystemClock.elapsedRealtime();
                        if (qv7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            qv7Var.Y = soundPool;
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
                                                    ef4.g(e, true);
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
                                                    ef4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = qv7Var.a0;
                        if (i3 == 0 && !qv7Var.c0) {
                            qv7Var.c0 = true;
                            i3 = qv7Var.Y.load(a.b, 2131624200, 1);
                            qv7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                qv7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                ef4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            case 4:
                qv7Var.Z(false);
                return;
            case 5:
                qv7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (qv7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            qv7Var.Y = soundPool2;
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
                                                    ef4.g(e3, true);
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
                                                    ef4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = qv7Var.Z;
                        if (i5 == 0 && !qv7Var.b0) {
                            qv7Var.b0 = true;
                            i5 = qv7Var.Y.load(a.b, 2131624197, 1);
                            qv7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                qv7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                ef4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        ef4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                lm6 lm6Var = qv7Var.c;
                ArrayList arrayList3 = qv7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    e97 e97Var2 = (e97) arrayList3.get(i7);
                    if (e97Var2 != null && e97Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) lm6Var.f(e97.B0(e97Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(e97Var2.f1());
                            if (sparseArray.size() <= 0) {
                                lm6Var.l(e97.B0(e97Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                ak7 messagesStorage = qv7Var.getMessagesStorage();
                messagesStorage.a.b(new xh7(messagesStorage, (byte) 17));
                if (z) {
                    qv7Var.Z(false);
                    return;
                }
                return;
            case 7:
                qv7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = qv7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                qv7Var.F.b();
                ak7 messagesStorage2 = qv7Var.getMessagesStorage();
                messagesStorage2.a.b(new xh7(messagesStorage2, (byte) 16));
                if (!isEmpty) {
                    qv7Var.Z(false);
                    return;
                }
                return;
            case 9:
                lm6 lm6Var2 = qv7Var.h;
                qv7.m0.b(qv7Var.e0, null);
                qv7Var.n.b();
                for (int i8 = 0; i8 < lm6Var2.m(); i8++) {
                    qv7.m0.b(((Integer) lm6Var2.n(i8)).intValue(), null);
                }
                lm6Var2.b();
                return;
            case 10:
                qv7Var.S(qv7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = qv7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    pv7 pv7Var = (pv7) arrayList5.get(i9);
                    Iterator it = pv7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (pv7Var.c.isEmpty()) {
                            ak7 messagesStorage3 = qv7Var.getMessagesStorage();
                            messagesStorage3.a.b(new bj7(messagesStorage3, pv7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            ak7 messagesStorage4 = qv7Var.getMessagesStorage();
                            messagesStorage4.a.b(new fd7(messagesStorage4, pv7Var, (byte) 29));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    qv7Var.Z(false);
                }
                qv7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = qv7Var.W;
                ArrayList arrayList6 = qv7Var.b;
                if (e21.a) {
                    ef4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    qv7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    ef4.g(e5, true);
                    return;
                }
            default:
                qv7Var.getNotificationCenter().a(qv7Var, 145);
                return;
        }
    }
}
