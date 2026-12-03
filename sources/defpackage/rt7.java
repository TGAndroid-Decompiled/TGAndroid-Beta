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
public final class rt7 implements Runnable {
    public final byte a;
    public final eu7 b;

    public rt7(eu7 eu7Var, byte b) {
        this.a = b;
        this.b = eu7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eu7 eu7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = eu7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    s87 s87Var = (s87) arrayList.get(i);
                    long B0 = s87.B0(s87Var.k);
                    TLRPC.Message message = s87Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !uh3.B(B0) && (s87Var.k.peer_id.channel_id == 0 || s87Var.z4())) {
                        arrayList2.add(0, s87Var);
                    }
                }
                if (!arrayList2.isEmpty() && !ol.o2(false) && !lka.A) {
                    ol.d3(new tt7(eu7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    eu7.m0.b(eu7Var.e0, null);
                    eu7Var.Z(true);
                    return;
                }
                eu7Var.R();
                return;
            case 2:
                eu7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - eu7Var.X) > 100) {
                        eu7Var.X = SystemClock.elapsedRealtime();
                        if (eu7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            eu7Var.Y = soundPool;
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
                                                    ue4.g(e, true);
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
                                                    ue4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = eu7Var.a0;
                        if (i3 == 0 && !eu7Var.c0) {
                            eu7Var.c0 = true;
                            i3 = eu7Var.Y.load(a.b, 2131624200, 1);
                            eu7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                eu7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                ue4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            case 4:
                eu7Var.Z(false);
                return;
            case 5:
                eu7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (eu7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            eu7Var.Y = soundPool2;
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
                                                    ue4.g(e3, true);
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
                                                    ue4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = eu7Var.Z;
                        if (i5 == 0 && !eu7Var.b0) {
                            eu7Var.b0 = true;
                            i5 = eu7Var.Y.load(a.b, 2131624197, 1);
                            eu7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                eu7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                ue4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        ue4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                zl6 zl6Var = eu7Var.c;
                ArrayList arrayList3 = eu7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    s87 s87Var2 = (s87) arrayList3.get(i7);
                    if (s87Var2 != null && s87Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) zl6Var.f(s87.B0(s87Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(s87Var2.e1());
                            if (sparseArray.size() <= 0) {
                                zl6Var.l(s87.B0(s87Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                oj7 messagesStorage = eu7Var.getMessagesStorage();
                messagesStorage.a.c(new kh7(messagesStorage, (byte) 16));
                if (z) {
                    eu7Var.Z(false);
                    return;
                }
                return;
            case 7:
                eu7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = eu7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                eu7Var.F.b();
                oj7 messagesStorage2 = eu7Var.getMessagesStorage();
                messagesStorage2.a.c(new kh7(messagesStorage2, (byte) 15));
                if (!isEmpty) {
                    eu7Var.Z(false);
                    return;
                }
                return;
            case 9:
                zl6 zl6Var2 = eu7Var.h;
                eu7.m0.b(eu7Var.e0, null);
                eu7Var.n.b();
                for (int i8 = 0; i8 < zl6Var2.m(); i8++) {
                    eu7.m0.b(((Integer) zl6Var2.n(i8)).intValue(), null);
                }
                zl6Var2.b();
                return;
            case 10:
                eu7Var.S(eu7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = eu7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    du7 du7Var = (du7) arrayList5.get(i9);
                    Iterator it = du7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (du7Var.c.isEmpty()) {
                            oj7 messagesStorage3 = eu7Var.getMessagesStorage();
                            messagesStorage3.a.c(new qi7(messagesStorage3, du7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            oj7 messagesStorage4 = eu7Var.getMessagesStorage();
                            messagesStorage4.a.c(new vc7(messagesStorage4, du7Var, (byte) 25));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    eu7Var.Z(false);
                }
                eu7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = eu7Var.W;
                ArrayList arrayList6 = eu7Var.b;
                if (d21.a) {
                    ue4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    eu7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    ue4.g(e5, true);
                    return;
                }
            default:
                eu7Var.getNotificationCenter().a(eu7Var, 143);
                return;
        }
    }
}
