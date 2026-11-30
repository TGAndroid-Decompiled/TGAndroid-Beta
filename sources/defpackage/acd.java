package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class acd extends Fragment implements i46 {
    public static final WeakHashMap b = new WeakHashMap();
    public final rg8 a = new rg8();

    @Override
    public final void a(String str, e46 e46Var) {
        this.a.a(str, e46Var);
    }

    @Override
    public final e46 b(Class cls, String str) {
        return (e46) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (e46 e46Var : ((Map) this.a.b).values()) {
            e46Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (e46 e46Var : ((Map) this.a.b).values()) {
            e46Var.onActivityResult(i, i2, intent);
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
        rg8 rg8Var = this.a;
        rg8Var.a = (byte) 5;
        for (e46 e46Var : ((Map) rg8Var.b).values()) {
            e46Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        rg8 rg8Var = this.a;
        rg8Var.a = (byte) 3;
        for (e46 e46Var : ((Map) rg8Var.b).values()) {
            e46Var.onResume();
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
        rg8 rg8Var = this.a;
        rg8Var.a = (byte) 2;
        for (e46 e46Var : ((Map) rg8Var.b).values()) {
            e46Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        rg8 rg8Var = this.a;
        rg8Var.a = (byte) 4;
        for (e46 e46Var : ((Map) rg8Var.b).values()) {
            e46Var.onStop();
        }
    }
}
