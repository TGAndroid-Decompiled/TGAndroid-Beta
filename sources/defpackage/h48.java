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
public final class h48 implements Runnable {
    public final byte a;
    public final t48 b;

    public h48(t48 t48Var, byte b) {
        this.a = b;
        this.b = t48Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t48 t48Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = t48Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    qh7 qh7Var = (qh7) arrayList.get(i);
                    long E0 = qh7.E0(qh7Var.k);
                    TLRPC.Message message = qh7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !im3.B(E0) && (qh7Var.k.peer_id.channel_id == 0 || qh7Var.L4())) {
                        arrayList2.add(0, qh7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !cn.r2(false) && !xwa.A) {
                    cn.g3(new j48(t48Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    t48.p0.b(t48Var.h0, null);
                    t48Var.Z(true);
                    return;
                }
                t48Var.R();
                return;
            case 2:
                t48Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - t48Var.a0) > 100) {
                        t48Var.a0 = SystemClock.elapsedRealtime();
                        if (t48Var.b0 == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            t48Var.b0 = soundPool;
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
                                                    rk4.g(e, true);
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
                                                    rk4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = t48Var.d0;
                        if (i3 == 0 && !t48Var.f0) {
                            t48Var.f0 = true;
                            i3 = t48Var.b0.load(a.b, 2131624215, 1);
                            t48Var.d0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                t48Var.b0.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                rk4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 4:
                t48Var.Z(false);
                return;
            case 5:
                t48Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (t48Var.b0 == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            t48Var.b0 = soundPool2;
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
                                                    rk4.g(e3, true);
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
                                                    rk4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = t48Var.c0;
                        if (i5 == 0 && !t48Var.e0) {
                            t48Var.e0 = true;
                            i5 = t48Var.b0.load(a.b, 2131624212, 1);
                            t48Var.c0 = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                t48Var.b0.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                rk4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        rk4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                jv6 jv6Var = t48Var.c;
                ArrayList arrayList3 = t48Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    qh7 qh7Var2 = (qh7) arrayList3.get(i7);
                    if (qh7Var2 != null && qh7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) jv6Var.f(qh7.E0(qh7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(qh7Var2.i1());
                            if (sparseArray.size() <= 0) {
                                jv6Var.l(qh7.E0(qh7Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                qs7 messagesStorage = t48Var.getMessagesStorage();
                messagesStorage.a.b(new oq7(messagesStorage, (byte) 18));
                if (z) {
                    t48Var.Z(false);
                    return;
                }
                return;
            case 7:
                t48Var.A();
                return;
            case 8:
                ArrayList arrayList4 = t48Var.H;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                t48Var.I.b();
                qs7 messagesStorage2 = t48Var.getMessagesStorage();
                messagesStorage2.a.b(new oq7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    t48Var.Z(false);
                    return;
                }
                return;
            case 9:
                jv6 jv6Var2 = t48Var.h;
                t48.p0.b(t48Var.h0, null);
                t48Var.n.b();
                for (int i8 = 0; i8 < jv6Var2.m(); i8++) {
                    t48.p0.b(((Integer) jv6Var2.n(i8)).intValue(), null);
                }
                jv6Var2.b();
                return;
            case 10:
                t48Var.S(t48Var.t());
                return;
            case 11:
                ArrayList arrayList5 = t48Var.H;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    s48 s48Var = (s48) arrayList5.get(i9);
                    Iterator it = s48Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (s48Var.c.isEmpty()) {
                            qs7 messagesStorage3 = t48Var.getMessagesStorage();
                            messagesStorage3.a.b(new tr7(messagesStorage3, s48Var.a, (byte) 1));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            qs7 messagesStorage4 = t48Var.getMessagesStorage();
                            messagesStorage4.a.b(new wq7(messagesStorage4, s48Var, (byte) 12));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    t48Var.Z(false);
                }
                t48Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = t48Var.Z;
                ArrayList arrayList6 = t48Var.b;
                if (e41.a) {
                    rk4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    t48Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    rk4.g(e5, true);
                    return;
                }
            default:
                t48Var.getNotificationCenter().a(t48Var, 145);
                return;
        }
    }
}
