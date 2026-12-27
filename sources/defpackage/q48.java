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
public final class q48 implements Runnable {
    public final byte a;
    public final c58 b;

    public q48(c58 c58Var, byte b) {
        this.a = b;
        this.b = c58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c58 c58Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = c58Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    vh7 vh7Var = (vh7) arrayList.get(i);
                    long E0 = vh7.E0(vh7Var.k);
                    TLRPC.Message message = vh7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !dm3.B(E0) && (vh7Var.k.peer_id.channel_id == 0 || vh7Var.L4())) {
                        arrayList2.add(0, vh7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !an.r2(false) && !pxa.A) {
                    an.h3(new s48(c58Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    c58.p0.b(c58Var.h0, null);
                    c58Var.Z(true);
                    return;
                }
                c58Var.R();
                return;
            case 2:
                c58Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - c58Var.a0) > 100) {
                        c58Var.a0 = SystemClock.elapsedRealtime();
                        if (c58Var.b0 == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            c58Var.b0 = soundPool;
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
                                                    mk4.g(e, true);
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
                                                    mk4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = c58Var.d0;
                        if (i3 == 0 && !c58Var.f0) {
                            c58Var.f0 = true;
                            i3 = c58Var.b0.load(a.b, 2131624215, 1);
                            c58Var.d0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                c58Var.b0.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                mk4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 4:
                c58Var.Z(false);
                return;
            case 5:
                c58Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (c58Var.b0 == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            c58Var.b0 = soundPool2;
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
                                                    mk4.g(e3, true);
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
                                                    mk4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = c58Var.c0;
                        if (i5 == 0 && !c58Var.e0) {
                            c58Var.e0 = true;
                            i5 = c58Var.b0.load(a.b, 2131624212, 1);
                            c58Var.c0 = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                c58Var.b0.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                mk4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        mk4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                fv6 fv6Var = c58Var.c;
                ArrayList arrayList3 = c58Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    vh7 vh7Var2 = (vh7) arrayList3.get(i7);
                    if (vh7Var2 != null && vh7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) fv6Var.f(vh7.E0(vh7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(vh7Var2.i1());
                            if (sparseArray.size() <= 0) {
                                fv6Var.l(vh7.E0(vh7Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                at7 messagesStorage = c58Var.getMessagesStorage();
                messagesStorage.a.b(new xq7(messagesStorage, (byte) 18));
                if (z) {
                    c58Var.Z(false);
                    return;
                }
                return;
            case 7:
                c58Var.A();
                return;
            case 8:
                ArrayList arrayList4 = c58Var.H;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                c58Var.I.b();
                at7 messagesStorage2 = c58Var.getMessagesStorage();
                messagesStorage2.a.b(new xq7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    c58Var.Z(false);
                    return;
                }
                return;
            case 9:
                fv6 fv6Var2 = c58Var.h;
                c58.p0.b(c58Var.h0, null);
                c58Var.n.b();
                for (int i8 = 0; i8 < fv6Var2.m(); i8++) {
                    c58.p0.b(((Integer) fv6Var2.n(i8)).intValue(), null);
                }
                fv6Var2.b();
                return;
            case 10:
                c58Var.S(c58Var.t());
                return;
            case 11:
                ArrayList arrayList5 = c58Var.H;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    b58 b58Var = (b58) arrayList5.get(i9);
                    Iterator it = b58Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (b58Var.c.isEmpty()) {
                            at7 messagesStorage3 = c58Var.getMessagesStorage();
                            messagesStorage3.a.b(new bs7(messagesStorage3, b58Var.a, (byte) 1));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            at7 messagesStorage4 = c58Var.getMessagesStorage();
                            messagesStorage4.a.b(new vq7(messagesStorage4, b58Var, (byte) 13));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    c58Var.Z(false);
                }
                c58Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = c58Var.Z;
                ArrayList arrayList6 = c58Var.b;
                if (a41.a) {
                    mk4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    c58Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    mk4.g(e5, true);
                    return;
                }
            default:
                c58Var.getNotificationCenter().a(c58Var, 145);
                return;
        }
    }
}
