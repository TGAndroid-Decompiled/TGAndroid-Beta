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
public final class kv7 implements Runnable {
    public final byte a;
    public final xv7 b;

    public kv7(xv7 xv7Var, byte b) {
        this.a = b;
        this.b = xv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xv7 xv7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = xv7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    k97 k97Var = (k97) arrayList.get(i);
                    long B0 = k97.B0(k97Var.k);
                    TLRPC.Message message = k97Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !ai3.B(B0) && (k97Var.k.peer_id.channel_id == 0 || k97Var.A4())) {
                        arrayList2.add(0, k97Var);
                    }
                }
                if (!arrayList2.isEmpty() && !ul.p2(false) && !fma.B) {
                    ul.e3(new mv7(xv7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    xv7.m0.b(xv7Var.e0, null);
                    xv7Var.Z(true);
                    return;
                }
                xv7Var.R();
                return;
            case 2:
                xv7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - xv7Var.X) > 100) {
                        xv7Var.X = SystemClock.elapsedRealtime();
                        if (xv7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            xv7Var.Y = soundPool;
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
                                                    if4.g(e, true);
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
                                                    if4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = xv7Var.a0;
                        if (i3 == 0 && !xv7Var.c0) {
                            xv7Var.c0 = true;
                            i3 = xv7Var.Y.load(a.b, 2131624201, 1);
                            xv7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                xv7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                if4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 4:
                xv7Var.Z(false);
                return;
            case 5:
                xv7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (xv7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            xv7Var.Y = soundPool2;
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
                                                    if4.g(e3, true);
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
                                                    if4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = xv7Var.Z;
                        if (i5 == 0 && !xv7Var.b0) {
                            xv7Var.b0 = true;
                            i5 = xv7Var.Y.load(a.b, 2131624198, 1);
                            xv7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                xv7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                if4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        if4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                qm6 qm6Var = xv7Var.c;
                ArrayList arrayList3 = xv7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    k97 k97Var2 = (k97) arrayList3.get(i7);
                    if (k97Var2 != null && k97Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) qm6Var.f(k97.B0(k97Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(k97Var2.f1());
                            if (sparseArray.size() <= 0) {
                                qm6Var.l(k97.B0(k97Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                gk7 messagesStorage = xv7Var.getMessagesStorage();
                messagesStorage.a.b(new di7(messagesStorage, (byte) 17));
                if (z) {
                    xv7Var.Z(false);
                    return;
                }
                return;
            case 7:
                xv7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = xv7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                xv7Var.F.b();
                gk7 messagesStorage2 = xv7Var.getMessagesStorage();
                messagesStorage2.a.b(new di7(messagesStorage2, (byte) 16));
                if (!isEmpty) {
                    xv7Var.Z(false);
                    return;
                }
                return;
            case 9:
                qm6 qm6Var2 = xv7Var.h;
                xv7.m0.b(xv7Var.e0, null);
                xv7Var.n.b();
                for (int i8 = 0; i8 < qm6Var2.m(); i8++) {
                    xv7.m0.b(((Integer) qm6Var2.n(i8)).intValue(), null);
                }
                qm6Var2.b();
                return;
            case 10:
                xv7Var.S(xv7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = xv7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    wv7 wv7Var = (wv7) arrayList5.get(i9);
                    Iterator it = wv7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (wv7Var.c.isEmpty()) {
                            gk7 messagesStorage3 = xv7Var.getMessagesStorage();
                            messagesStorage3.a.b(new hj7(messagesStorage3, wv7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            gk7 messagesStorage4 = xv7Var.getMessagesStorage();
                            messagesStorage4.a.b(new od7(messagesStorage4, wv7Var, (byte) 29));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    xv7Var.Z(false);
                }
                xv7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = xv7Var.W;
                ArrayList arrayList6 = xv7Var.b;
                if (j21.a) {
                    if4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    xv7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    if4.g(e5, true);
                    return;
                }
            default:
                xv7Var.getNotificationCenter().a(xv7Var, 145);
                return;
        }
    }
}
