package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Map;
import java.util.WeakHashMap;
public final class qgf extends Fragment implements dg6 {
    public static final WeakHashMap b = new WeakHashMap();
    public final kv8 a = new kv8();

    @Override
    public final void a(String str, zf6 zf6Var) {
        this.a.a(str, zf6Var);
    }

    @Override
    public final zf6 b(Class cls, String str) {
        return (zf6) cls.cast(((Map) this.a.b).get(str));
    }

    @Override
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (zf6 zf6Var : ((Map) this.a.b).values()) {
            zf6Var.dump(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override
    public final Activity e() {
        return getActivity();
    }

    @Override
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        for (zf6 zf6Var : ((Map) this.a.b).values()) {
            zf6Var.onActivityResult(i, i2, intent);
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
        kv8 kv8Var = this.a;
        kv8Var.a = (byte) 5;
        for (zf6 zf6Var : ((Map) kv8Var.b).values()) {
            zf6Var.onDestroy();
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        kv8 kv8Var = this.a;
        kv8Var.a = (byte) 3;
        for (zf6 zf6Var : ((Map) kv8Var.b).values()) {
            zf6Var.onResume();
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
        kv8 kv8Var = this.a;
        kv8Var.a = (byte) 2;
        for (zf6 zf6Var : ((Map) kv8Var.b).values()) {
            zf6Var.onStart();
        }
    }

    @Override
    public final void onStop() {
        super.onStop();
        kv8 kv8Var = this.a;
        kv8Var.a = (byte) 4;
        for (zf6 zf6Var : ((Map) kv8Var.b).values()) {
            zf6Var.onStop();
        }
    }
}
