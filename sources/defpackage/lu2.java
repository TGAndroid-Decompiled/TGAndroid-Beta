package defpackage;

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.util.DesugarCollections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
public final class lu2 extends bu2 {
    public final byte d;
    public final Object e;
    public final int f;
    public volatile Object g;

    public lu2(String str, Set set, int i, byte b) {
        super(str);
        this.d = b;
        switch (b) {
            case 1:
                super(str);
                Set unmodifiableSet = DesugarCollections.unmodifiableSet(new HashSet(set));
                this.e = unmodifiableSet;
                this.f = i;
                this.g = unmodifiableSet;
                return;
            default:
                Set unmodifiableSet2 = DesugarCollections.unmodifiableSet(new HashSet(set));
                this.e = unmodifiableSet2;
                this.f = i;
                this.g = unmodifiableSet2;
                return;
        }
    }

    @Override
    public final boolean b(SharedPreferences.Editor editor, pcc pccVar) {
        String str;
        switch (this.d) {
            case 0:
                if (pccVar instanceof qcc) {
                    qcc qccVar = (qcc) pccVar;
                    HashSet hashSet = new HashSet();
                    int size = qccVar.value.size();
                    for (int i = 0; i < size; i++) {
                        pcc pccVar2 = qccVar.value.get(i);
                        if (pccVar2 instanceof tcc) {
                            double d = ((tcc) pccVar2).value;
                            if (d == Math.rint(d) && Math.abs(d) < 9.223372036854776E18d) {
                                hashSet.add(Long.valueOf((long) d));
                            }
                        } else if (pccVar2 instanceof vcc) {
                            String str2 = ((vcc) pccVar2).value;
                            Long l = null;
                            if (str2 != null) {
                                try {
                                    l = Long.valueOf(Long.parseLong(str2));
                                } catch (NumberFormatException unused) {
                                }
                            }
                            if (l != null) {
                                hashSet.add(l);
                            }
                        }
                    }
                    if (!hashSet.equals((Set) this.g)) {
                        this.g = DesugarCollections.unmodifiableSet(hashSet);
                        HashSet hashSet2 = new HashSet();
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            hashSet2.add(Long.toString(((Long) it.next()).longValue()));
                        }
                        editor.putStringSet(e(), hashSet2);
                        return true;
                    }
                }
                return false;
            case 1:
                if (pccVar instanceof qcc) {
                    qcc qccVar2 = (qcc) pccVar;
                    HashSet hashSet3 = new HashSet();
                    int size2 = qccVar2.value.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        pcc pccVar3 = qccVar2.value.get(i2);
                        if ((pccVar3 instanceof vcc) && (str = ((vcc) pccVar3).value) != null) {
                            hashSet3.add(str);
                        }
                    }
                    if (!hashSet3.equals((Set) this.g)) {
                        this.g = DesugarCollections.unmodifiableSet(hashSet3);
                        editor.putStringSet(e(), new HashSet<>(hashSet3));
                        return true;
                    }
                }
                return false;
            default:
                if (pccVar instanceof vcc) {
                    String str3 = ((vcc) pccVar).value;
                    if (!TextUtils.equals(str3, (String) this.g)) {
                        this.g = str3;
                        editor.putString(e(), str3);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final boolean c(SharedPreferences.Editor editor) {
        switch (this.d) {
            case 0:
                if (this.f != 2 || ((Set) this.g).equals((Set) this.e)) {
                    return false;
                }
                this.g = (Set) this.e;
                editor.remove(e());
                return true;
            case 1:
                if (this.f != 2 || ((Set) this.g).equals((Set) this.e)) {
                    return false;
                }
                this.g = (Set) this.e;
                editor.remove(e());
                return true;
            default:
                if (this.f != 2 || TextUtils.equals((String) this.g, (String) this.e)) {
                    return false;
                }
                this.g = (String) this.e;
                editor.remove(e());
                return true;
        }
    }

    @Override
    public final void d(android.content.SharedPreferences r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu2.d(android.content.SharedPreferences):void");
    }

    public final String toString() {
        switch (this.d) {
            case 0:
                return this.a + "=" + ((Set) this.g);
            case 1:
                return this.a + "=" + ((Set) this.g);
            default:
                return this.a + "=" + ((String) this.g);
        }
    }

    public lu2(int i, String str, String str2) {
        super(str);
        this.d = (byte) 2;
        this.e = str2;
        this.f = i;
        this.g = str2;
    }
}
