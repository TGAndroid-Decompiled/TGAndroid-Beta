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
public final class ex7 implements Runnable {
    public final byte a;
    public final qx7 b;

    public ex7(qx7 qx7Var, byte b) {
        this.a = b;
        this.b = qx7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qx7 qx7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = qx7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    bb7 bb7Var = (bb7) arrayList.get(i);
                    long B0 = bb7.B0(bb7Var.k);
                    TLRPC.Message message = bb7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !si3.B(B0) && (bb7Var.k.peer_id.channel_id == 0 || bb7Var.B4())) {
                        arrayList2.add(0, bb7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !bm.q2(false) && !hoa.B) {
                    bm.f3(new gx7(qx7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    qx7.m0.b(qx7Var.e0, null);
                    qx7Var.Z(true);
                    return;
                }
                qx7Var.R();
                return;
            case 2:
                qx7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - qx7Var.X) > 100) {
                        qx7Var.X = SystemClock.elapsedRealtime();
                        if (qx7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            qx7Var.Y = soundPool;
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
                                                    cg4.g(e, true);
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
                                                    cg4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = qx7Var.a0;
                        if (i3 == 0 && !qx7Var.c0) {
                            qx7Var.c0 = true;
                            i3 = qx7Var.Y.load(a.b, 2131624201, 1);
                            qx7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                qx7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                cg4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    return;
                }
            case 4:
                qx7Var.Z(false);
                return;
            case 5:
                qx7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (qx7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            qx7Var.Y = soundPool2;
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
                                                    cg4.g(e3, true);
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
                                                    cg4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = qx7Var.Z;
                        if (i5 == 0 && !qx7Var.b0) {
                            qx7Var.b0 = true;
                            i5 = qx7Var.Y.load(a.b, 2131624198, 1);
                            qx7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                qx7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                cg4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        cg4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                uo6 uo6Var = qx7Var.c;
                ArrayList arrayList3 = qx7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    bb7 bb7Var2 = (bb7) arrayList3.get(i7);
                    if (bb7Var2 != null && bb7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) uo6Var.f(bb7.B0(bb7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(bb7Var2.f1());
                            if (sparseArray.size() <= 0) {
                                uo6Var.l(bb7.B0(bb7Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                am7 messagesStorage = qx7Var.getMessagesStorage();
                messagesStorage.a.b(new yj7(messagesStorage, (byte) 18));
                if (z) {
                    qx7Var.Z(false);
                    return;
                }
                return;
            case 7:
                qx7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = qx7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                qx7Var.F.b();
                am7 messagesStorage2 = qx7Var.getMessagesStorage();
                messagesStorage2.a.b(new yj7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    qx7Var.Z(false);
                    return;
                }
                return;
            case 9:
                uo6 uo6Var2 = qx7Var.h;
                qx7.m0.b(qx7Var.e0, null);
                qx7Var.n.b();
                for (int i8 = 0; i8 < uo6Var2.m(); i8++) {
                    qx7.m0.b(((Integer) uo6Var2.n(i8)).intValue(), null);
                }
                uo6Var2.b();
                return;
            case 10:
                qx7Var.S(qx7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = qx7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    px7 px7Var = (px7) arrayList5.get(i9);
                    Iterator it = px7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (px7Var.c.isEmpty()) {
                            am7 messagesStorage3 = qx7Var.getMessagesStorage();
                            messagesStorage3.a.b(new cl7(messagesStorage3, px7Var.a, (byte) 1));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            am7 messagesStorage4 = qx7Var.getMessagesStorage();
                            messagesStorage4.a.b(new gl7(messagesStorage4, px7Var, (byte) 2));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    qx7Var.Z(false);
                }
                qx7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = qx7Var.W;
                ArrayList arrayList6 = qx7Var.b;
                if (o21.a) {
                    cg4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    qx7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    cg4.g(e5, true);
                    return;
                }
            default:
                qx7Var.getNotificationCenter().a(qx7Var, 145);
                return;
        }
    }
}
