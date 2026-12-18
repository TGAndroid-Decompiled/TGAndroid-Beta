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
public final class h38 implements Runnable {
    public final byte a;
    public final t38 b;

    public h38(t38 t38Var, byte b) {
        this.a = b;
        this.b = t38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t38 t38Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = t38Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    ug7 ug7Var = (ug7) arrayList.get(i);
                    long B0 = ug7.B0(ug7Var.k);
                    TLRPC.Message message = ug7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !gl3.B(B0) && (ug7Var.k.peer_id.channel_id == 0 || ug7Var.E4())) {
                        arrayList2.add(0, ug7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !cm.q2(false) && !hwa.B) {
                    cm.f3(new j38(t38Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    t38.p0.b(t38Var.h0, null);
                    t38Var.Z(true);
                    return;
                }
                t38Var.R();
                return;
            case 2:
                t38Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - t38Var.a0) > 100) {
                        t38Var.a0 = SystemClock.elapsedRealtime();
                        if (t38Var.b0 == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            t38Var.b0 = soundPool;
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
                                                    pj4.g(e, true);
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
                                                    pj4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = t38Var.d0;
                        if (i3 == 0 && !t38Var.f0) {
                            t38Var.f0 = true;
                            i3 = t38Var.b0.load(a.b, 2131624214, 1);
                            t38Var.d0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                t38Var.b0.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                pj4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 4:
                t38Var.Z(false);
                return;
            case 5:
                t38Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (t38Var.b0 == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            t38Var.b0 = soundPool2;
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
                                                    pj4.g(e3, true);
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
                                                    pj4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = t38Var.c0;
                        if (i5 == 0 && !t38Var.e0) {
                            t38Var.e0 = true;
                            i5 = t38Var.b0.load(a.b, 2131624211, 1);
                            t38Var.c0 = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                t38Var.b0.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                pj4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        pj4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                cu6 cu6Var = t38Var.c;
                ArrayList arrayList3 = t38Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    ug7 ug7Var2 = (ug7) arrayList3.get(i7);
                    if (ug7Var2 != null && ug7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) cu6Var.f(ug7.B0(ug7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(ug7Var2.f1());
                            if (sparseArray.size() <= 0) {
                                cu6Var.l(ug7.B0(ug7Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                sr7 messagesStorage = t38Var.getMessagesStorage();
                messagesStorage.a.b(new qp7(messagesStorage, (byte) 18));
                if (z) {
                    t38Var.Z(false);
                    return;
                }
                return;
            case 7:
                t38Var.A();
                return;
            case 8:
                ArrayList arrayList4 = t38Var.H;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                t38Var.I.b();
                sr7 messagesStorage2 = t38Var.getMessagesStorage();
                messagesStorage2.a.b(new qp7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    t38Var.Z(false);
                    return;
                }
                return;
            case 9:
                cu6 cu6Var2 = t38Var.h;
                t38.p0.b(t38Var.h0, null);
                t38Var.n.b();
                for (int i8 = 0; i8 < cu6Var2.m(); i8++) {
                    t38.p0.b(((Integer) cu6Var2.n(i8)).intValue(), null);
                }
                cu6Var2.b();
                return;
            case 10:
                t38Var.S(t38Var.t());
                return;
            case 11:
                ArrayList arrayList5 = t38Var.H;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    s38 s38Var = (s38) arrayList5.get(i9);
                    Iterator it = s38Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (s38Var.c.isEmpty()) {
                            sr7 messagesStorage3 = t38Var.getMessagesStorage();
                            messagesStorage3.a.b(new vq7(messagesStorage3, s38Var.a, (byte) 1));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            sr7 messagesStorage4 = t38Var.getMessagesStorage();
                            messagesStorage4.a.b(new dq7(messagesStorage4, s38Var, (byte) 11));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    t38Var.Z(false);
                }
                t38Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = t38Var.Z;
                ArrayList arrayList6 = t38Var.b;
                if (g31.a) {
                    pj4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    t38Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    pj4.g(e5, true);
                    return;
                }
            default:
                t38Var.getNotificationCenter().a(t38Var, 145);
                return;
        }
    }
}
