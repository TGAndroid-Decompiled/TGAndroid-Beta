package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;
public class sbg implements OnCompleteListener, pj9 {
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public sbg(String str, byte b) {
        this.a = b;
        switch (b) {
            case 7:
                sbg sbgVar = new sbg((byte) 6);
                this.b = sbgVar;
                this.d = sbgVar;
                this.c = str;
                return;
            case 11:
                sbg sbgVar2 = new sbg((byte) 8);
                this.b = sbgVar2;
                this.d = sbgVar2;
                this.c = str;
                return;
            case 16:
                sbg sbgVar3 = new sbg((byte) 10);
                this.b = sbgVar3;
                this.d = sbgVar3;
                this.c = str;
                return;
            default:
                ul9 ul9Var = new ul9((byte) 22, false);
                this.b = ul9Var;
                this.d = ul9Var;
                this.c = str;
                return;
        }
    }

    public final void a(m85 m85Var) {
        try {
            e2i e2iVar = (e2i) this.c;
            xag xagVar = new xag(m85Var);
            Parcel R = e2iVar.R();
            smg.c(R, xagVar);
            e2iVar.V(R, 9);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z;
        alg algVar = (alg) this.b;
        String str = (String) this.c;
        e96 e96Var = (e96) this.d;
        fni fniVar = (fni) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (algVar.G == 2) {
            z = true;
        } else {
            z = false;
        }
        ryh.j("Not connected to device", z);
        adg adgVar = (adg) fniVar.k();
        Parcel R = adgVar.R();
        R.writeString(str);
        jmg.c(R, e96Var);
        adgVar.W(R, 13);
        synchronized (algVar.s) {
            if (algVar.p != null) {
                algVar.i(2477);
            }
            algVar.p = taskCompletionSource;
        }
    }

    public final void b(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void c(Object obj, String str) {
        sbg sbgVar = new sbg((byte) 6);
        ((sbg) this.d).d = sbgVar;
        this.d = sbgVar;
        sbgVar.b = obj;
        sbgVar.c = str;
    }

    @Override
    public final void onComplete(Task task) {
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        qva qvaVar = ((zz9) this.b).a;
        synchronized (qvaVar) {
            qvaVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 4:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.c);
                sb.append('{');
                ul9 ul9Var = (ul9) this.b;
                while (true) {
                    ul9Var = (ul9) ul9Var.c;
                    if (ul9Var != null) {
                        Object obj = ul9Var.b;
                        sb.append(str);
                        if (obj != null && obj.getClass().isArray()) {
                            String deepToString = Arrays.deepToString(new Object[]{obj});
                            sb.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                        } else {
                            sb.append(obj);
                        }
                        str = ", ";
                    } else {
                        sb.append('}');
                        return sb.toString();
                    }
                }
                break;
            case 7:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.c);
                sb2.append('{');
                sbg sbgVar = (sbg) ((sbg) this.b).d;
                while (sbgVar != null) {
                    Object obj2 = sbgVar.b;
                    sb2.append(str);
                    String str2 = (String) sbgVar.c;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj2 != null && obj2.getClass().isArray()) {
                        String deepToString2 = Arrays.deepToString(new Object[]{obj2});
                        sb2.append((CharSequence) deepToString2, 1, deepToString2.length() - 1);
                    } else {
                        sb2.append(obj2);
                    }
                    sbgVar = (sbg) sbgVar.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 11:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                sbg sbgVar2 = (sbg) ((sbg) this.b).d;
                while (sbgVar2 != null) {
                    Object obj3 = sbgVar2.b;
                    sb3.append(str);
                    String str3 = (String) sbgVar2.c;
                    if (str3 != null) {
                        sb3.append(str3);
                        sb3.append('=');
                    }
                    if (obj3 != null && obj3.getClass().isArray()) {
                        String deepToString3 = Arrays.deepToString(new Object[]{obj3});
                        sb3.append((CharSequence) deepToString3, 1, deepToString3.length() - 1);
                    } else {
                        sb3.append(obj3);
                    }
                    sbgVar2 = (sbg) sbgVar2.d;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            case 16:
                StringBuilder sb4 = new StringBuilder(32);
                sb4.append((String) this.c);
                sb4.append('{');
                sbg sbgVar3 = (sbg) ((sbg) this.b).d;
                while (sbgVar3 != null) {
                    Object obj4 = sbgVar3.b;
                    sb4.append(str);
                    String str4 = (String) sbgVar3.c;
                    if (str4 != null) {
                        sb4.append(str4);
                        sb4.append('=');
                    }
                    if (obj4 != null && obj4.getClass().isArray()) {
                        String deepToString4 = Arrays.deepToString(new Object[]{obj4});
                        sb4.append((CharSequence) deepToString4, 1, deepToString4.length() - 1);
                    } else {
                        sb4.append(obj4);
                    }
                    sbgVar3 = (sbg) sbgVar3.d;
                    str = ", ";
                }
                sb4.append('}');
                return sb4.toString();
            default:
                return super.toString();
        }
    }

    public sbg(Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.d = obj2;
    }

    public sbg() {
        this.a = (byte) 9;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public sbg(sj9 sj9Var) {
        this.a = (byte) 5;
        this.d = sj9Var;
        this.c = new AtomicLong((hf1.b.nextLong() & 65535) * 10000);
    }

    public sbg(p8a p8aVar, e2i e2iVar) {
        this.a = (byte) 1;
        this.c = e2iVar;
        ryh.h(p8aVar);
        this.b = p8aVar;
    }

    public sbg(byte b) {
        this.a = b;
    }
}
