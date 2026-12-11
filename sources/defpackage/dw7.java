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
public final class dw7 implements Runnable {
    public final byte a;
    public final pw7 b;

    public dw7(pw7 pw7Var, byte b) {
        this.a = b;
        this.b = pw7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pw7 pw7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = pw7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    ca7 ca7Var = (ca7) arrayList.get(i);
                    long B0 = ca7.B0(ca7Var.k);
                    TLRPC.Message message = ca7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !fi3.B(B0) && (ca7Var.k.peer_id.channel_id == 0 || ca7Var.A4())) {
                        arrayList2.add(0, ca7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !am.q2(false) && !uma.B) {
                    am.f3(new fw7(pw7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    pw7.m0.b(pw7Var.e0, null);
                    pw7Var.Z(true);
                    return;
                }
                pw7Var.R();
                return;
            case 2:
                pw7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - pw7Var.X) > 100) {
                        pw7Var.X = SystemClock.elapsedRealtime();
                        if (pw7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            pw7Var.Y = soundPool;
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
                                                    lf4.g(e, true);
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
                                                    lf4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = pw7Var.a0;
                        if (i3 == 0 && !pw7Var.c0) {
                            pw7Var.c0 = true;
                            i3 = pw7Var.Y.load(a.b, 2131624201, 1);
                            pw7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                pw7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                lf4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 4:
                pw7Var.Z(false);
                return;
            case 5:
                pw7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (pw7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            pw7Var.Y = soundPool2;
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
                                                    lf4.g(e3, true);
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
                                                    lf4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = pw7Var.Z;
                        if (i5 == 0 && !pw7Var.b0) {
                            pw7Var.b0 = true;
                            i5 = pw7Var.Y.load(a.b, 2131624198, 1);
                            pw7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                pw7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                lf4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        lf4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                vn6 vn6Var = pw7Var.c;
                ArrayList arrayList3 = pw7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    ca7 ca7Var2 = (ca7) arrayList3.get(i7);
                    if (ca7Var2 != null && ca7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) vn6Var.f(ca7.B0(ca7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(ca7Var2.f1());
                            if (sparseArray.size() <= 0) {
                                vn6Var.l(ca7.B0(ca7Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                zk7 messagesStorage = pw7Var.getMessagesStorage();
                messagesStorage.a.b(new xi7(messagesStorage, (byte) 17));
                if (z) {
                    pw7Var.Z(false);
                    return;
                }
                return;
            case 7:
                pw7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = pw7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                pw7Var.F.b();
                zk7 messagesStorage2 = pw7Var.getMessagesStorage();
                messagesStorage2.a.b(new xi7(messagesStorage2, (byte) 16));
                if (!isEmpty) {
                    pw7Var.Z(false);
                    return;
                }
                return;
            case 9:
                vn6 vn6Var2 = pw7Var.h;
                pw7.m0.b(pw7Var.e0, null);
                pw7Var.n.b();
                for (int i8 = 0; i8 < vn6Var2.m(); i8++) {
                    pw7.m0.b(((Integer) vn6Var2.n(i8)).intValue(), null);
                }
                vn6Var2.b();
                return;
            case 10:
                pw7Var.S(pw7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = pw7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    ow7 ow7Var = (ow7) arrayList5.get(i9);
                    Iterator it = ow7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (ow7Var.c.isEmpty()) {
                            zk7 messagesStorage3 = pw7Var.getMessagesStorage();
                            messagesStorage3.a.b(new ak7(messagesStorage3, ow7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            zk7 messagesStorage4 = pw7Var.getMessagesStorage();
                            messagesStorage4.a.b(new fk7(messagesStorage4, ow7Var, (byte) 2));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    pw7Var.Z(false);
                }
                pw7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = pw7Var.W;
                ArrayList arrayList6 = pw7Var.b;
                if (o21.a) {
                    lf4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    pw7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    lf4.g(e5, true);
                    return;
                }
            default:
                pw7Var.getNotificationCenter().a(pw7Var, 145);
                return;
        }
    }
}
