package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.SparseArray;
import java.util.WeakHashMap;
public abstract class ku9 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static void a(ju9 ju9Var, int i, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (c) {
            WeakHashMap weakHashMap = b;
            SparseArray sparseArray = (SparseArray) weakHashMap.get(ju9Var);
            if (sparseArray == null) {
                sparseArray = new SparseArray();
                weakHashMap.put(ju9Var, sparseArray);
            }
            sparseArray.append(i, new iu9(colorStateList, ju9Var.a.getConfiguration(), theme));
        }
    }
}
