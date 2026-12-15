package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class ikd extends Fragment implements y96 {
    public static final WeakHashMap b = new WeakHashMap();
    public final mn8 a = new mn8();

    @Override
    public final void a(String str, u96 u96Var) {
        this.a.a(str, u96Var);
    }

    @Override
    public final u96 b(Class cls, String str) {
        return (u96) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (u96 u96Var : ((Map) this.a.b).values()) {
            u96Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (u96 u96Var : ((Map) this.a.b).values()) {
            u96Var.onActivityResult(i, i2, intent);
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.a.b(bundle);
    }

    @Override
    public final void onDestroy() {
        super.onDestroy();
        mn8 mn8Var = this.a;
        mn8Var.a = (byte) 5;
        for (u96 u96Var : ((Map) mn8Var.b).values()) {
            u96Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        mn8 mn8Var = this.a;
        mn8Var.a = (byte) 3;
        for (u96 u96Var : ((Map) mn8Var.b).values()) {
            u96Var.onResume();
        }
    }

    @Override
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.a.c(bundle);
    }

    @Override
    public final void onStart() {
        super.onStart();
        mn8 mn8Var = this.a;
        mn8Var.a = (byte) 2;
        for (u96 u96Var : ((Map) mn8Var.b).values()) {
            u96Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        mn8 mn8Var = this.a;
        mn8Var.a = (byte) 4;
        for (u96 u96Var : ((Map) mn8Var.b).values()) {
            u96Var.onStop();
        }
    }
}
