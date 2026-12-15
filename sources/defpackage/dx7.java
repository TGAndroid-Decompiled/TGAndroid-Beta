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
public final class dx7 implements Runnable {
    public final byte a;
    public final px7 b;

    public dx7(px7 px7Var, byte b) {
        this.a = b;
        this.b = px7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        px7 px7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = px7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    ab7 ab7Var = (ab7) arrayList.get(i);
                    long B0 = ab7.B0(ab7Var.k);
                    TLRPC.Message message = ab7Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !si3.B(B0) && (ab7Var.k.peer_id.channel_id == 0 || ab7Var.B4())) {
                        arrayList2.add(0, ab7Var);
                    }
                }
                if (!arrayList2.isEmpty() && !bm.q2(false) && !goa.B) {
                    bm.f3(new fx7(px7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    px7.m0.b(px7Var.e0, null);
                    px7Var.Z(true);
                    return;
                }
                px7Var.R();
                return;
            case 2:
                px7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - px7Var.X) > 100) {
                        px7Var.X = SystemClock.elapsedRealtime();
                        if (px7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            px7Var.Y = soundPool;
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
                                                    bg4.g(e, true);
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
                                                    bg4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = px7Var.a0;
                        if (i3 == 0 && !px7Var.c0) {
                            px7Var.c0 = true;
                            i3 = px7Var.Y.load(a.b, 2131624201, 1);
                            px7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                px7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                bg4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    return;
                }
            case 4:
                px7Var.Z(false);
                return;
            case 5:
                px7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (px7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            px7Var.Y = soundPool2;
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
                                                    bg4.g(e3, true);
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
                                                    bg4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = px7Var.Z;
                        if (i5 == 0 && !px7Var.b0) {
                            px7Var.b0 = true;
                            i5 = px7Var.Y.load(a.b, 2131624198, 1);
                            px7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                px7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                bg4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        bg4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                to6 to6Var = px7Var.c;
                ArrayList arrayList3 = px7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    ab7 ab7Var2 = (ab7) arrayList3.get(i7);
                    if (ab7Var2 != null && ab7Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) to6Var.f(ab7.B0(ab7Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(ab7Var2.f1());
                            if (sparseArray.size() <= 0) {
                                to6Var.l(ab7.B0(ab7Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                zl7 messagesStorage = px7Var.getMessagesStorage();
                messagesStorage.a.b(new xj7(messagesStorage, (byte) 18));
                if (z) {
                    px7Var.Z(false);
                    return;
                }
                return;
            case 7:
                px7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = px7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                px7Var.F.b();
                zl7 messagesStorage2 = px7Var.getMessagesStorage();
                messagesStorage2.a.b(new xj7(messagesStorage2, (byte) 17));
                if (!isEmpty) {
                    px7Var.Z(false);
                    return;
                }
                return;
            case 9:
                to6 to6Var2 = px7Var.h;
                px7.m0.b(px7Var.e0, null);
                px7Var.n.b();
                for (int i8 = 0; i8 < to6Var2.m(); i8++) {
                    px7.m0.b(((Integer) to6Var2.n(i8)).intValue(), null);
                }
                to6Var2.b();
                return;
            case 10:
                px7Var.S(px7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = px7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    ox7 ox7Var = (ox7) arrayList5.get(i9);
                    Iterator it = ox7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (ox7Var.c.isEmpty()) {
                            zl7 messagesStorage3 = px7Var.getMessagesStorage();
                            messagesStorage3.a.b(new bl7(messagesStorage3, ox7Var.a, (byte) 1));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            zl7 messagesStorage4 = px7Var.getMessagesStorage();
                            messagesStorage4.a.b(new fl7(messagesStorage4, ox7Var, (byte) 2));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    px7Var.Z(false);
                }
                px7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = px7Var.W;
                ArrayList arrayList6 = px7Var.b;
                if (o21.a) {
                    bg4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    px7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    bg4.g(e5, true);
                    return;
                }
            default:
                px7Var.getNotificationCenter().a(px7Var, 145);
                return;
        }
    }
}
