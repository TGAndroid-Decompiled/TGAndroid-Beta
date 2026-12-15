package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.SparseArray;
import java.util.WeakHashMap;
public abstract class sm9 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static void a(rm9 rm9Var, int i, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (c) {
            WeakHashMap weakHashMap = b;
            SparseArray sparseArray = (SparseArray) weakHashMap.get(rm9Var);
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                weakHashMap.put(rm9Var, sparseArray);
            }
            sparseArray.append(i, new qm9(colorStateList, rm9Var.a.getConfiguration(), theme));
        }
    }
}
