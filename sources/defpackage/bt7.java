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
public final class bt7 implements Runnable {
    public final byte a;
    public final ot7 b;

    public bt7(ot7 ot7Var, byte b) {
        this.a = b;
        this.b = ot7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ot7 ot7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ot7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    a87 a87Var = (a87) arrayList.get(i);
                    long B0 = a87.B0(a87Var.k);
                    TLRPC.Message message = a87Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !bh3.B(B0) && (a87Var.k.peer_id.channel_id == 0 || a87Var.z4())) {
                        arrayList2.add(0, a87Var);
                    }
                }
                if (!arrayList2.isEmpty() && !gl.o2(false) && !vja.B) {
                    gl.d3(new dt7(ot7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    ot7.m0.b(ot7Var.e0, null);
                    ot7Var.Z(true);
                    return;
                }
                ot7Var.R();
                return;
            case 2:
                ot7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - ot7Var.X) > 100) {
                        ot7Var.X = SystemClock.elapsedRealtime();
                        if (ot7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            ot7Var.Y = soundPool;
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
                                                    ae4.g(e, true);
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
                                                    ae4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = ot7Var.a0;
                        if (i3 == 0 && !ot7Var.c0) {
                            ot7Var.c0 = true;
                            i3 = ot7Var.Y.load(a.b, 2131624200, 1);
                            ot7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                ot7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                ae4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 4:
                ot7Var.Z(false);
                return;
            case 5:
                ot7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (ot7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            ot7Var.Y = soundPool2;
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
                                                    ae4.g(e3, true);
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
                                                    ae4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = ot7Var.Z;
                        if (i5 == 0 && !ot7Var.b0) {
                            ot7Var.b0 = true;
                            i5 = ot7Var.Y.load(a.b, 2131624197, 1);
                            ot7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                ot7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                ae4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        ae4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                gl6 gl6Var = ot7Var.c;
                ArrayList arrayList3 = ot7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    a87 a87Var2 = (a87) arrayList3.get(i7);
                    if (a87Var2 != null && a87Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) gl6Var.f(a87.B0(a87Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(a87Var2.e1());
                            if (sparseArray.size() <= 0) {
                                gl6Var.l(a87.B0(a87Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                vi7 messagesStorage = ot7Var.getMessagesStorage();
                messagesStorage.a.c(new sg7(messagesStorage, (byte) 16));
                if (z) {
                    ot7Var.Z(false);
                    return;
                }
                return;
            case 7:
                ot7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = ot7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                ot7Var.F.b();
                vi7 messagesStorage2 = ot7Var.getMessagesStorage();
                messagesStorage2.a.c(new sg7(messagesStorage2, (byte) 15));
                if (!isEmpty) {
                    ot7Var.Z(false);
                    return;
                }
                return;
            case 9:
                gl6 gl6Var2 = ot7Var.h;
                ot7.m0.b(ot7Var.e0, null);
                ot7Var.n.b();
                for (int i8 = 0; i8 < gl6Var2.m(); i8++) {
                    ot7.m0.b(((Integer) gl6Var2.n(i8)).intValue(), null);
                }
                gl6Var2.b();
                return;
            case 10:
                ot7Var.S(ot7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = ot7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    nt7 nt7Var = (nt7) arrayList5.get(i9);
                    Iterator it = nt7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (nt7Var.c.isEmpty()) {
                            vi7 messagesStorage3 = ot7Var.getMessagesStorage();
                            messagesStorage3.a.c(new xh7(messagesStorage3, nt7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            vi7 messagesStorage4 = ot7Var.getMessagesStorage();
                            messagesStorage4.a.c(new dc7(messagesStorage4, nt7Var, (byte) 24));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    ot7Var.Z(false);
                }
                ot7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = ot7Var.W;
                ArrayList arrayList6 = ot7Var.b;
                if (r11.a) {
                    ae4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    ot7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    ae4.g(e5, true);
                    return;
                }
            default:
                ot7Var.getNotificationCenter().a(ot7Var, 143);
                return;
        }
    }
}
