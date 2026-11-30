package defpackage;

import android.util.Log;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
public final class kd0 implements jr4 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList m;
    public ArrayList n;
    public boolean o;
    public ArrayList p;
    public final mr4 q;
    public boolean r;
    public int s;

    public kd0(mr4 mr4Var) {
        mr4Var.H();
        lq4 lq4Var = mr4Var.w;
        if (lq4Var != null) {
            lq4Var.b.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.s = -1;
        this.q = mr4Var;
    }

    @Override
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (mr4.K(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (this.g) {
            this.q.d.add(this);
            return true;
        }
        return true;
    }

    public final void b(cs4 cs4Var) {
        this.a.add(cs4Var);
        cs4Var.d = this.b;
        cs4Var.e = this.c;
        cs4Var.f = this.d;
        cs4Var.g = this.e;
    }

    public final void c(int i) {
        cs4 cs4Var;
        if (this.g) {
            if (mr4.K(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                jq4 jq4Var = ((cs4) arrayList.get(i2)).b;
                if (jq4Var != null) {
                    jq4Var.J += i;
                    if (mr4.K(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + cs4Var.b + " to " + cs4Var.b.J);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            cs4 cs4Var = (cs4) arrayList.get(size);
            if (cs4Var.c) {
                if (cs4Var.a == 8) {
                    cs4Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = cs4Var.b.P;
                    cs4Var.a = 2;
                    cs4Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        cs4 cs4Var2 = (cs4) arrayList.get(i2);
                        if (cs4Var2.c && cs4Var2.b.P == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int e(boolean z, boolean z2) {
        if (!this.r) {
            if (mr4.K(2)) {
                Log.v("FragmentManager", "Commit: " + this);
                PrintWriter printWriter = new PrintWriter(new pg6());
                g("  ", printWriter, true);
                printWriter.close();
            }
            this.r = true;
            boolean z3 = this.g;
            mr4 mr4Var = this.q;
            if (z3) {
                this.s = mr4Var.k.getAndIncrement();
            } else {
                this.s = -1;
            }
            if (z2) {
                mr4Var.y(this, z);
            }
            return this.s;
        }
        llb.g("commit already called");
        return 0;
    }

    public final void f(int i, jq4 jq4Var, String str) {
        String str2 = jq4Var.c0;
        if (str2 != null) {
            bs4.c(jq4Var, str2);
        }
        Class<?> cls = jq4Var.getClass();
        int modifiers = cls.getModifiers();
        if (!cls.isAnonymousClass() && Modifier.isPublic(modifiers) && (!cls.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (str != null) {
                String str3 = jq4Var.Q;
                if (str3 != null && !str.equals(str3)) {
                    StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                    sb.append(jq4Var);
                    sb.append(": was ");
                    llb.g(uv6.p(jq4Var.Q, " now ", str, sb));
                    return;
                }
                jq4Var.Q = str;
            }
            if (i != 0) {
                if (i != -1) {
                    int i2 = jq4Var.O;
                    if (i2 != 0 && i2 != i) {
                        StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                        sb2.append(jq4Var);
                        int i3 = jq4Var.O;
                        sb2.append(": was ");
                        sb2.append(i3);
                        sb2.append(" now ");
                        sb2.append(i);
                        throw new IllegalStateException(sb2.toString());
                    }
                    jq4Var.O = i;
                    jq4Var.P = i;
                } else {
                    throw new IllegalArgumentException("Can't add fragment " + jq4Var + " with tag " + str + " to container view with no id");
                }
            }
            b(new cs4(1, jq4Var));
            jq4Var.K = this.q;
            return;
        }
        String canonicalName = cls.getCanonicalName();
        throw new IllegalStateException("Fragment " + canonicalName + " must be a public static class to be  properly recreated from instance state.");
    }

    public final void g(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.r);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Operations:");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                cs4 cs4Var = (cs4) arrayList.get(i);
                switch (cs4Var.a) {
                    case 0:
                        str2 = "NULL";
                        break;
                    case 1:
                        str2 = "ADD";
                        break;
                    case 2:
                        str2 = "REPLACE";
                        break;
                    case 3:
                        str2 = "REMOVE";
                        break;
                    case 4:
                        str2 = "HIDE";
                        break;
                    case 5:
                        str2 = "SHOW";
                        break;
                    case 6:
                        str2 = "DETACH";
                        break;
                    case 7:
                        str2 = "ATTACH";
                        break;
                    case 8:
                        str2 = "SET_PRIMARY_NAV";
                        break;
                    case 9:
                        str2 = "UNSET_PRIMARY_NAV";
                        break;
                    case 10:
                        str2 = "OP_SET_MAX_LIFECYCLE";
                        break;
                    default:
                        str2 = "cmd=" + cs4Var.a;
                        break;
                }
                printWriter.print(str);
                printWriter.print("  Op #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.print(str2);
                printWriter.print(" ");
                printWriter.println(cs4Var.b);
                if (z) {
                    if (cs4Var.d != 0 || cs4Var.e != 0) {
                        printWriter.print(str);
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(cs4Var.d));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(cs4Var.e));
                    }
                    if (cs4Var.f != 0 || cs4Var.g != 0) {
                        printWriter.print(str);
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(cs4Var.f));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(cs4Var.g));
                    }
                }
            }
        }
    }

    public final void h(jq4 jq4Var) {
        mr4 mr4Var = jq4Var.K;
        if (mr4Var != null && mr4Var != this.q) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + jq4Var.toString() + " is already attached to a FragmentManager.");
        }
        b(new cs4(3, jq4Var));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
